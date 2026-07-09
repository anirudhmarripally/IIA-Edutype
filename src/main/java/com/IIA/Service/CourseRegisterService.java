package com.IIA.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.EnumCollections.CourseRegistrationStatus;
import com.IIA.Helper.EnumCollections.OrderStatus;
import com.IIA.Helper.EnumCollections.PaymentMode;
import com.IIA.Helper.EnumCollections.PaymentStatus;
import com.IIA.Helper.EnumCollections.TransactionType;
import com.IIA.Helper.EnumCollections.WalletBalanceType;
import com.IIA.Helper.EnumCollections.WalletTransactionStatus;
import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.Cart;
import com.IIA.Models.CartItem;
import com.IIA.Models.CourseProgram;
import com.IIA.Models.CourseRegister;
import com.IIA.Models.CourseRegisterItem;
import com.IIA.Models.User;
import com.IIA.Models.Wallet;
import com.IIA.Models.WalletTransaction;
import com.IIA.Repositories.CartRepository;
import com.IIA.Repositories.CourseProgramRepository;
import com.IIA.Repositories.CourseRegisterItemrepository;
import com.IIA.Repositories.CourseRegisterRepository;
import com.IIA.Repositories.UserRepository;
import com.IIA.Repositories.WalletRepository;
import com.IIA.Repositories.WalletTransactionRepository;

import jakarta.transaction.Transactional;

@Service
public class CourseRegisterService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private CourseProgramRepository courseProgramRepository;
	
	@Autowired
	private CourseRegisterRepository courseRegisterRepository;
	
	@Autowired
	private CartRepository cartRepository;
	
	@Autowired
	private CourseRegisterItemrepository courseRegisterItemrepository;
	
	@Autowired
	private WalletRepository walletRepository;
	
	@Autowired
	private WalletTransactionRepository transactionRepository;


	public List<CourseRegister> getRegistrations(Long userId) {
		return courseRegisterRepository.findAllByUserId(userId);
	}

	public CourseRegister getRegisterdById(Long id) {
		return courseRegisterRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("order not found"));
	}

	public List<CourseRegister> getAllRegisteredForVendor(Long vendorId) {
		return courseRegisterRepository.findByVendorId(vendorId).stream()
	            .map(order -> filterItemsByVendor(order, vendorId))
	            .collect(Collectors.toList());
	    }

	    private CourseRegister filterItemsByVendor(CourseRegister order, Long vendorId) {
	        CourseRegister filtered = new CourseRegister();
	        // Copy all order properties
	        BeanUtils.copyProperties(order, filtered, "items");
	        
	        // Filter items
	        List<CourseRegisterItem> vendorItems = order.getItems().stream()
	            .filter(item -> vendorId.equals(item.getVendorId()))
	            .collect(Collectors.toList());
	        
	        filtered.setItems(vendorItems);
	        return filtered;
	    }

	@Transactional
	public CourseRegister placeOrderFromCart(Long userId, PaymentMode paymentMode, WalletBalanceType walletType) {
	    // 1️⃣ Validate user
	    User user = userRepository.findById(userId)
	        .orElseThrow(() -> new ResourceNotFoundException("User not found"));

	    // 2️⃣ Load cart
	    Cart cart = cartRepository.findByUserId(userId)
	        .orElseThrow(() -> new RuntimeException("Cart not found"));

	    if (cart.getItems().isEmpty()) {
	        throw new RuntimeException("Cart is empty.");
	    }

	    // 3️⃣ Prepare the register
	    CourseRegister reg = new CourseRegister();
	    reg.setUserId(userId);
	    reg.setUserName(user.getUsername());
	    reg.setRegisteredDate(LocalDate.now());
	    reg.setRegistrationStatus(CourseRegistrationStatus.PENDING);
	    reg.setPaymentMode(paymentMode);
	    reg.setWalletBalanceType(walletType);
	    reg.setOrderStatus(OrderStatus.PENDING);
	    reg.setName(user.getName());
	    reg.setEmail(user.getEmail());
	    reg.setPhoneNumber(user.getPhoneNumber());

	    BigDecimal totalPrice = BigDecimal.ZERO;
	    BigDecimal totalGst = BigDecimal.ZERO;
	    Long vendorId = null;

	    List<CourseRegisterItem> registerItems = new ArrayList<>();

	    // 4️⃣ Build items
	    for (CartItem item : cart.getItems()) {
	        CourseProgram course = courseProgramRepository.findById(item.getCourseId())
	            .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

	        // Check duplicate registration
	        courseRegisterItemrepository.findByCourseIdAndCourseRegister_UserId(
	            course.getId(), userId
	        ).ifPresent(r -> {
	            throw new RuntimeException("Already registered: " + course.getTitle());
	        });

	        if (vendorId == null) {
	            vendorId = course.getVendor().getVendorId();
//	            reg.setVendorId(vendorId);
	        }
	        

	        BigDecimal price = item.getPrice();
	        BigDecimal gst = item.getGst();
	        BigDecimal itemTotal = price.add(gst);

	        totalPrice = totalPrice.add(price);
	        totalGst = totalGst.add(gst);

	        CourseRegisterItem itemEntity = new CourseRegisterItem();
	        itemEntity.setCourseId(course.getId());
	        itemEntity.setCourseName(course.getTitle());
	        itemEntity.setPrice(price);
	        itemEntity.setGst(gst);
	        itemEntity.setTotal(itemTotal);
	        itemEntity.setVendorId(course.getVendor().getVendorId());
	        itemEntity.setCourseRegister(reg);
	        itemEntity.setVendorName(course.getVendor().getOwnerName());
	        registerItems.add(itemEntity);
	    }

	    // 5️⃣ Platform charges
	    BigDecimal subtotal = totalPrice.add(totalGst);
	    BigDecimal platformCharges = cart.getPlatformCharges() != null
	        ? cart.getPlatformCharges()
	        : subtotal.multiply(BigDecimal.valueOf(0.02));

	    // 6️⃣ Totals
	    reg.setPrice(totalPrice);
	    reg.setGst(totalGst);
	    reg.setPlatformCharges(platformCharges);
	    reg.setGrandTotal(subtotal.add(platformCharges));
	    reg.setItems(registerItems);

	    // 7️⃣ Payment handling
	    switch (paymentMode) {
	        case WALLET:
	            if (walletType == null) {
	                throw new RuntimeException("Wallet type must be specified for WALLET payment.");
	            }

	            Wallet wallet = walletRepository.findByUser_Id(userId)
	                .orElseThrow(() -> new RuntimeException("Wallet not found"));

	            BigDecimal walletBalance;
	            if (walletType == WalletBalanceType.SELF_LOADED) {
	                walletBalance = wallet.getSelfLoadedAmount();
	            } else if (walletType == WalletBalanceType.COMPANY_LOADED) {
	                walletBalance = wallet.getCompanyLoadedAmount();
	            } else {
	                walletBalance = wallet.getCashbackAmount();
	            }

	            if (walletBalance.compareTo(reg.getGrandTotal()) < 0) {
	                throw new RuntimeException("Insufficient wallet balance.");
	            }

	            // Deduct balance
	            if (walletType == WalletBalanceType.SELF_LOADED) {
	                wallet.setSelfLoadedAmount(wallet.getSelfLoadedAmount().subtract(reg.getGrandTotal()));
	            } else if (walletType == WalletBalanceType.COMPANY_LOADED) {
	                wallet.setCompanyLoadedAmount(wallet.getCompanyLoadedAmount().subtract(reg.getGrandTotal()));
	            } else {
	                wallet.setCashbackAmount(wallet.getCashbackAmount().subtract(reg.getGrandTotal()));
	            }

	            // Update total balance
	            wallet.setTotalBalance(
	                wallet.getSelfLoadedAmount()
	                    .add(wallet.getCompanyLoadedAmount())
	                    .add(wallet.getCashbackAmount())
	            );
	            walletRepository.save(wallet);

	            // Record transaction
	            WalletTransaction transaction = new WalletTransaction();
	            transaction.setWallet(wallet);
	            transaction.setAmount(reg.getGrandTotal());
	            transaction.setBalanceType(walletType);
	            transaction.setDescription("Payment for course registration");
	            transaction.setTransactionType(TransactionType.DEBIT);
	            transaction.setStatus(WalletTransactionStatus.SUCCESS);
	            transaction.setTransactionReference(UUID.randomUUID().toString());
	            transactionRepository.save(transaction);

	            reg.setPaymentStatus(PaymentStatus.PAID);
	            break;

	        case UPI:
	        case CASH:
	            reg.setPaymentStatus(PaymentStatus.PENDING);
	            break;

	        default:
	            throw new RuntimeException("Unsupported payment mode.");
	    }

	    // 8️⃣ Save order
	    CourseRegister saved = courseRegisterRepository.save(reg);

	    // 9️⃣ Clear cart
	    cart.getItems().clear();
	    cartRepository.save(cart);

	    return saved;
	}

	 public CourseRegister updateOrderStatus(Long id, CourseRegistrationStatus status, PaymentStatus paymentStatus,OrderStatus orderStatus) {
	        CourseRegister order = courseRegisterRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("order not found"));
	        if (status != null) {
	            order.setRegistrationStatus(status);
	        }
	        if (paymentStatus != null) {
	            order.setPaymentStatus(paymentStatus);
	        }
	        if(orderStatus!=null) {
	        	order.setOrderStatus(orderStatus);
	        }
	        return courseRegisterRepository.save(order);
	    }
	 public void deleteOrder(Long id) {
	        CourseRegister order = courseRegisterRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("order not found"));
	        courseRegisterRepository.delete(order);
	    }

	public List<CourseRegister> getAllOrder() {
		return courseRegisterRepository.findAll();
	}
}
