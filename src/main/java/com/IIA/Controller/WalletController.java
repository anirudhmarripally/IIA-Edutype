package com.IIA.Controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Helper.EnumCollections.WalletTransactionStatus;
import com.IIA.Models.Wallet;
import com.IIA.Models.WalletTransaction;
import com.IIA.Service.WalletService;

@RestController
@RequestMapping("/wallet")
public class WalletController {
	
	@Autowired
	private WalletService walletService;
	
	@PostMapping("/addCash/self-loaded")
	public ResponseEntity<?> selfLoaded(
	        @RequestParam Long userId,
	        @RequestParam BigDecimal amount,
	        @RequestParam String paymentId,   // Razorpay payment_id
	        @RequestParam String orderId     // Razorpay order_id
	            // Razorpay signature
	) {
	    WalletTransaction walletTransaction = walletService.selfLoaded(userId, amount, paymentId, orderId);
	    return new ResponseEntity<>(walletTransaction, HttpStatus.CREATED);
	}

	@GetMapping("/user/{userId}")
	public ResponseEntity<?> getUserTransactions(@PathVariable Long userId) {
		Wallet wallets = walletService.getUserTransactions(userId);
		return ResponseEntity.ok(wallets);
	}
	@GetMapping("/user/transactions/{userId}")
	public ResponseEntity<?> getAllUserTransactions(@PathVariable Long userId){
		List<WalletTransaction> transactions = walletService.getAllUserTransactions(userId);
		return ResponseEntity.ok(transactions);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllWallet(){
		List<WalletTransaction> wallets = walletService.getAllWallet();
		return ResponseEntity.ok(wallets);
	}
//	@PostMapping("/company-load")
//	public ResponseEntity<?> companyLoaded(@RequestParam Long userId, @RequestParam BigDecimal amount) {
//		WalletTransaction transaction = walletService.companyLoaded(userId,amount);
//		return new ResponseEntity<>(transaction,HttpStatus.CREATED);
//	}
	@PostMapping("/addCash/company-loaded")
	public ResponseEntity<?> companyLoaded(
	        @RequestBody List<Long> userIds,
	        @RequestParam BigDecimal amount,
	        @RequestParam String paymentId,   // Razorpay payment_id
	        @RequestParam String orderId     // Razorpay order_id
	       // Razorpay signature
	) {
	    List<WalletTransaction> transactions = walletService.companyLoaded(userIds, amount, paymentId, orderId);
	    return new ResponseEntity<>(transactions, HttpStatus.CREATED);
	}
	@GetMapping("/transactions/company-loaded")
	public ResponseEntity<?> getAllCompanyLoadedTransactions() {
	    List<WalletTransaction> transactions = walletService.getAllCompanyLoadedTransactions();
	    return ResponseEntity.ok(transactions);
	}


}
