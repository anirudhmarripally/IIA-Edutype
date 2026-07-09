package com.IIA.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.Cart;
import com.IIA.Models.CartItem;
import com.IIA.Models.CourseProgram;
import com.IIA.Models.SuperAdminBilling;
import com.IIA.Repositories.CartItemRepository;
import com.IIA.Repositories.CartRepository;
import com.IIA.Repositories.CourseProgramRepository;
import com.IIA.Repositories.CourseRegisterItemrepository;
import com.IIA.Repositories.CourseRegisterRepository;
import com.IIA.Repositories.SuperAdminBillingRepository;
import com.IIA.Repositories.UserRepository;

@Service
public class CartService {

	private final CartRepository cartRepository;
	private final CourseProgramRepository courseProgramRepository;
	private final UserRepository userRepository;
	private final CartItemRepository cartItemRepository;
	private final SuperAdminBillingRepository billingRepository;
	private final CourseRegisterItemrepository courseRegisterItemrepository;

	public CartService(CartRepository cartRepository, CourseProgramRepository courseProgramRepository,
			UserRepository userRepository, CartItemRepository cartItemRepository,SuperAdminBillingRepository billingRepository,CourseRegisterItemrepository courseRegisterItemrepository) {
		super();
		this.cartRepository = cartRepository;
		this.courseProgramRepository = courseProgramRepository;
		this.userRepository = userRepository;
		this.cartItemRepository = cartItemRepository;
		this.billingRepository = billingRepository;
		this.courseRegisterItemrepository = courseRegisterItemrepository;
	}

//	public Cart addToCart(Long userId, Long courseId) {
//	    userRepository.findById(userId)
//	        .orElseThrow(() -> new ResourceNotFoundException("User not found"));
//
//	    Cart cart = cartRepository.findByUserId(userId).orElseGet(() -> {
//	        Cart newCart = new Cart();
//	        newCart.setUserId(userId);
//	        return cartRepository.save(newCart);
//	    });
//
//	    boolean exists = cart.getItems()
//	        .stream()
//	        .anyMatch(i -> i.getCourseId().equals(courseId));
//
//	    if (exists) {
//	        throw new RuntimeException("Course already in cart");
//	    }
//
//	    CourseProgram course = courseProgramRepository.findById(courseId)
//	        .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
//
//	    BigDecimal price = course.getPrice();
//	    BigDecimal gstPercent = course.getGst();
//	    BigDecimal gst = price.multiply(gstPercent)
//                .divide(BigDecimal.valueOf(100))
//                .setScale(2, RoundingMode.HALF_UP);
//
//	    CartItem item = new CartItem();
//	    item.setCourseId(courseId);
//	    item.setCourseName(course.getTitle());
//	    item.setPrice(price);
//	    item.setGst(gst);
//	    item.setDescriptionImage(course.getDescriptionImage());
//	    item.setCart(cart);
//
//	    cart.getItems().add(item);
//
//	    // 🟡 Recalculate totals
//	    BigDecimal subtotal = cart.getItems().stream()
//	        .map(CartItem::getPrice)
//	        .reduce(BigDecimal.ZERO, BigDecimal::add);
//
//	    BigDecimal totalGst = cart.getItems().stream()
//	        .map(CartItem::getGst)
//	        .reduce(BigDecimal.ZERO, BigDecimal::add);
//
//	    BigDecimal platformCharges = subtotal.multiply(BigDecimal.valueOf(0.02)); // 2% platform fee
//
//	    BigDecimal grandTotal = subtotal.add(totalGst).add(platformCharges);
//
//	    cart.setSubtotal(subtotal);
//	    cart.setGstTotal(totalGst);
//	    cart.setPlatformCharges(platformCharges);
//	    cart.setGrandTotal(grandTotal);
//
//	    return cartRepository.save(cart);
//	}
	public Cart addToCart(Long userId, Long courseId) {
	    userRepository.findById(userId)
	        .orElseThrow(() -> new ResourceNotFoundException("User not found"));

	    // ✅ 1. Check if already purchased
	    if (courseRegisterItemrepository.existsByCourseIdAndCourseRegister_UserId(courseId, userId)) {
	        throw new RuntimeException("Course already purchased");
	    }

	    // ✅ 2. Get or create cart
	    Cart cart = cartRepository.findByUserId(userId)
	        .orElseGet(() -> {
	            Cart newCart = new Cart();
	            newCart.setUserId(userId);
	            return cartRepository.save(newCart);
	        });

	    // ✅ 3. Check if already in cart
	    boolean existsInCart = cart.getItems()
	        .stream()
	        .anyMatch(i -> i.getCourseId().equals(courseId));

	    if (existsInCart) {
	        throw new RuntimeException("Course already in cart");
	    }

	    // ✅ 4. Add new item
	    CourseProgram course = courseProgramRepository.findById(courseId)
	        .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

	    BigDecimal price = course.getPrice();
	    BigDecimal gst = price.multiply(course.getGst())
	            .divide(BigDecimal.valueOf(100))
	            .setScale(2, RoundingMode.HALF_UP);

	    CartItem item = new CartItem();
	    item.setCourseId(courseId);
	    item.setCourseName(course.getTitle());
	    item.setPrice(price);
	    item.setGst(gst);
	    item.setDescriptionImage(course.getDescriptionImage());
	    item.setCart(cart);

	    cart.getItems().add(item);

	    recalculateTotals(cart);

	    return cartRepository.save(cart);
	}




	public Cart getCartById(Long cartId) {
		return cartRepository.findById(cartId).orElseThrow(() -> new ResourceNotFoundException("Cart not found"));
	}

	public List<Cart> getCartsByUser(Long userId) {
		return cartRepository.findAllByUserId(userId);
	}

	public void removeItem(Long cartId, Long itemId) {
	    Cart cart = getCartById(cartId);

	    CartItem itemToRemove = cart.getItems().stream()
	        .filter(i -> i.getId().equals(itemId))
	        .findFirst()
	        .orElseThrow(() -> new ResourceNotFoundException("Item not found in cart"));

	    cart.getItems().remove(itemToRemove);
	    itemToRemove.setCart(null); // Clear the reference to avoid FK issues

	    recalculateTotals(cart);

	    cartRepository.save(cart);
	}

	public void clearCart(Long cartId) {
	    Cart cart = getCartById(cartId);
	    cart.getItems().clear();

	    recalculateTotals(cart);

	    cartRepository.save(cart);
	}

	private void recalculateTotals(Cart cart) {
	    BigDecimal subtotal = cart.getItems().stream()
	        .map(CartItem::getPrice)
	        .reduce(BigDecimal.ZERO, BigDecimal::add);

	    BigDecimal totalGst = cart.getItems().stream()
	        .map(CartItem::getGst)
	        .reduce(BigDecimal.ZERO, BigDecimal::add);

	    SuperAdminBilling billing = billingRepository.findById(1L)
	        .orElseThrow(() -> new RuntimeException("Platform billing settings not found"));

	    // Apply platform charges if visible
	    BigDecimal platformCharges = BigDecimal.ZERO;
	    if (billing.isPlatformChargesVisiblity() && billing.getPlatformCharges() != null) {
	        platformCharges = subtotal.multiply(billing.getPlatformCharges())
	            .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
	    }

	    // Apply commission charges if visible
	    BigDecimal commissionCharges = BigDecimal.ZERO;
	    if (billing.isCommissionChargesVisiblity() && billing.getCommissionCharges() != null) {
	        commissionCharges = subtotal.multiply(billing.getCommissionCharges())
	            .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
	    }

	    BigDecimal grandTotal = subtotal.add(totalGst).add(platformCharges).add(commissionCharges);

	    cart.setSubtotal(subtotal);
	    cart.setGstTotal(totalGst);
	    cart.setPlatformCharges(platformCharges);
	    cart.setGrandTotal(grandTotal);
	}


}
