package com.IIA.Models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.IIA.Helper.EnumCollections.TransactionType;
import com.IIA.Helper.EnumCollections.WalletBalanceType;
import com.IIA.Helper.EnumCollections.WalletTransactionStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class WalletTransaction {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "wallet_id")
	@JsonIgnore
	private Wallet wallet;

	@Enumerated(EnumType.STRING)
	private WalletBalanceType balanceType; // SELF_LOADED, etc.

	@Enumerated(EnumType.STRING)
	private TransactionType transactionType; // CREDIT or DEBIT

	private BigDecimal amount;

	@Enumerated(EnumType.STRING)
	private WalletTransactionStatus status; // SUCCESS or FAILED

	private String description;

	private String transactionReference; // e.g., UUID or payment gateway ref
	private String paymentId; // Razorpay payment_id
	private String orderId; // Razorpay order_id
	private String signature; // Razorpay signature for verification
	private LocalDateTime transactionTime = LocalDateTime.now();

	@JsonProperty("userId")
	public Long userId() {
		return wallet != null ? wallet.getUser().getId() : null;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Wallet getWallet() {
		return wallet;
	}

	public void setWallet(Wallet wallet) {
		this.wallet = wallet;
	}

	public WalletBalanceType getBalanceType() {
		return balanceType;
	}

	public void setBalanceType(WalletBalanceType balanceType) {
		this.balanceType = balanceType;
	}

	public TransactionType getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(TransactionType transactionType) {
		this.transactionType = transactionType;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public WalletTransactionStatus getStatus() {
		return status;
	}

	public void setStatus(WalletTransactionStatus status) {
		this.status = status;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getTransactionReference() {
		return transactionReference;
	}

	public void setTransactionReference(String transactionReference) {
		this.transactionReference = transactionReference;
	}

	public LocalDateTime getTransactionTime() {
		return transactionTime;
	}

	public void setTransactionTime(LocalDateTime transactionTime) {
		this.transactionTime = transactionTime;
	}

	public String getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getSignature() {
		return signature;
	}

	public void setSignature(String signature) {
		this.signature = signature;
	}

	public WalletTransaction(Long id, Wallet wallet, WalletBalanceType balanceType, TransactionType transactionType,
			BigDecimal amount, WalletTransactionStatus status, String description, String transactionReference,
			String paymentId, String orderId, String signature, LocalDateTime transactionTime) {
		super();
		this.id = id;
		this.wallet = wallet;
		this.balanceType = balanceType;
		this.transactionType = transactionType;
		this.amount = amount;
		this.status = status;
		this.description = description;
		this.transactionReference = transactionReference;
		this.paymentId = paymentId;
		this.orderId = orderId;
		this.signature = signature;
		this.transactionTime = transactionTime;
	}

	public WalletTransaction() {
		super();
		// TODO Auto-generated constructor stub
	}

}
