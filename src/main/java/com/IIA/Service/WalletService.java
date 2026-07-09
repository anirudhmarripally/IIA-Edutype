package com.IIA.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.EnumCollections.TransactionType;
import com.IIA.Helper.EnumCollections.WalletBalanceType;
import com.IIA.Helper.EnumCollections.WalletTransactionStatus;
import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.User;
import com.IIA.Models.Wallet;
import com.IIA.Models.WalletTransaction;
import com.IIA.Repositories.UserRepository;
import com.IIA.Repositories.WalletRepository;
import com.IIA.Repositories.WalletTransactionRepository;

import jakarta.transaction.Transactional;



@Service
public class WalletService {
	
	@Autowired
	private WalletRepository walletRepository;
	
	@Autowired
	private WalletTransactionRepository transactionRepositroy;
	
	@Autowired
	private UserRepository userRepository;

	public WalletTransaction selfLoaded(Long userId, BigDecimal amount, String paymentId, String orderId) {
	    if (amount.compareTo(BigDecimal.ZERO) <= 0) {
	        throw new IllegalArgumentException("Amount must be greater than zero");
	    }

	    User user = userRepository.findById(userId)
	            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

	    Wallet wallet = walletRepository.findByUser_Id(userId).orElseGet(() -> {
	        Wallet w = new Wallet();
	        w.setUser(user);
	        w.setSelfLoadedAmount(BigDecimal.ZERO);
	        w.setCompanyLoadedAmount(BigDecimal.ZERO);
	        w.setCashbackAmount(BigDecimal.ZERO);
	        w.setTotalBalance(BigDecimal.ZERO);
	        return w;
	    });

	    // Update wallet balance
	    wallet.setSelfLoadedAmount(wallet.getSelfLoadedAmount().add(amount));
	    wallet.setTotalBalance(wallet.getTotalBalance().add(amount));
	    walletRepository.save(wallet);

	    // Create transaction
	    WalletTransaction transaction = new WalletTransaction();
	    transaction.setWallet(wallet);
	    transaction.setAmount(amount);
	    transaction.setBalanceType(WalletBalanceType.SELF_LOADED);
	    transaction.setTransactionType(TransactionType.CREDIT);
	    transaction.setStatus(WalletTransactionStatus.SUCCESS); // Assume verified
	    transaction.setDescription("Self-loaded wallet via Razorpay");
//	    transaction.setTransactionReference(UUID.randomUUID().toString());

	    // Razorpay fields
	    transaction.setPaymentId(paymentId);
	    transaction.setOrderId(orderId);
//	    transaction.setSignature(signature);

	    return transactionRepositroy.save(transaction);
	}



	public Wallet getUserTransactions(Long userId) {
		return walletRepository.findByUser_Id(userId).orElseThrow(() -> new ResourceNotFoundException("user not found"));
	}

	public List<WalletTransaction> getAllUserTransactions(Long userId) {
		return transactionRepositroy.findByWalletUserId(userId);
	}

	public WalletTransaction companyLoaded(Long userId, BigDecimal amount) {
		if(amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("amount is too low");
		}
		User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("user not found"));
		
		Wallet wallet = walletRepository.findByUser_Id(userId).orElseGet(() -> {
            Wallet w = new Wallet();
            w.setUser(user);
            w.setSelfLoadedAmount(BigDecimal.ZERO);
            w.setCompanyLoadedAmount(BigDecimal.ZERO);
            w.setCashbackAmount(BigDecimal.ZERO);
            w.setTotalBalance(BigDecimal.ZERO);
            return w;
        });
        wallet.setUser(user);
		wallet.setCompanyLoadedAmount(wallet.getCompanyLoadedAmount().add(amount));
		wallet.setTotalBalance(wallet.getTotalBalance().add(amount));
		walletRepository.save(wallet);
		
		WalletTransaction transaction = new WalletTransaction();
		transaction.setAmount(amount);
		transaction.setBalanceType(WalletBalanceType.COMPANY_LOADED);
		transaction.setDescription("company loaded amount");
		transaction.setStatus(WalletTransactionStatus.SUCCESS);
		transaction.setTransactionReference(transaction.getTransactionReference());
		transaction.setTransactionType(TransactionType.CREDIT);
		transaction.setWallet(wallet);
		
		return transactionRepositroy.save(transaction);
	}

	public List<WalletTransaction> getAllWallet() {
		return transactionRepositroy.findAll();
	}

	@Transactional
	public List<WalletTransaction> companyLoaded(
	        List<Long> userIds,
	        BigDecimal amount,
	        String paymentId,
	        String orderId
	    
	) {
	    if (amount.compareTo(BigDecimal.ZERO) <= 0) {
	        throw new IllegalArgumentException("Amount must be greater than zero");
	    }

	    List<WalletTransaction> transactions = new ArrayList<>();

	    for (Long userId : userIds) {
	        User user = userRepository.findById(userId)
	                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

	        Wallet wallet = walletRepository.findByUser_Id(userId).orElseGet(() -> {
	            Wallet w = new Wallet();
	            w.setUser(user);
	            w.setSelfLoadedAmount(BigDecimal.ZERO);
	            w.setCompanyLoadedAmount(BigDecimal.ZERO);
	            w.setCashbackAmount(BigDecimal.ZERO);
	            w.setTotalBalance(BigDecimal.ZERO);
	            return w;
	        });

	        // Update wallet
	        wallet.setCompanyLoadedAmount(wallet.getCompanyLoadedAmount().add(amount));
	        wallet.setTotalBalance(wallet.getTotalBalance().add(amount));
	        walletRepository.save(wallet);

	        // Create transaction
	        WalletTransaction transaction = new WalletTransaction();
	        transaction.setWallet(wallet);
	        transaction.setAmount(amount);
	        transaction.setBalanceType(WalletBalanceType.COMPANY_LOADED);
	        transaction.setTransactionType(TransactionType.CREDIT);
	        transaction.setStatus(WalletTransactionStatus.SUCCESS); // Verified or assumed successful
	        transaction.setDescription("Company-loaded wallet via Razorpay");
//	        transaction.setTransactionReference(UUID.randomUUID().toString());

	        // Razorpay fields
	        transaction.setPaymentId(paymentId);
	        transaction.setOrderId(orderId);
//	        transaction.setSignature(signature);

	        transactions.add(transactionRepositroy.save(transaction));
	    }

	    return transactions;
	}
	public List<WalletTransaction> getAllCompanyLoadedTransactions() {
	    return transactionRepositroy.findByBalanceType(WalletBalanceType.COMPANY_LOADED);
	}



}
