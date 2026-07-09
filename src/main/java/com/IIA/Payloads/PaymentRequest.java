package com.IIA.Payloads;

import java.math.BigDecimal;

import com.IIA.Helper.EnumCollections.Approval;
import com.IIA.Helper.EnumCollections.PaymentStatus;
import com.IIA.Helper.EnumCollections.PlanType;

public class PaymentRequest {
	private Long id;
	private Long vendorId;
	private Long subscriptionPlanId;
	private BigDecimal amount;
	private String transactionId;
	private PaymentStatus status;
	private Approval approval;
	private String name;
	private String mobileNumber;
	private String email;
	private String city;
	private PlanType planType;
	private String username;

	public PaymentRequest(Long id, BigDecimal amount, Long subscriptionPlanId, PlanType planType, Long vendorId, String name,
			String city, String email, String mobileNumber, String username, String transactionId,
			PaymentStatus status, Approval approval) {
		// TODO Auto-generated constructor stub
		this.id = id;
		this.amount = amount;
		this.subscriptionPlanId = subscriptionPlanId;
		this.planType = planType;
		this.vendorId = vendorId;
		this.name = name;
		this.city = city;
		this.email = email;
		this.mobileNumber = mobileNumber;
		this.username = username;
		this.transactionId = transactionId;
		this.status = status;
		this.approval = approval;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getVendorId() {
		return vendorId;
	}

	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
	}

	public Long getSubscriptionPlanId() {
		return subscriptionPlanId;
	}

	public void setSubscriptionPlanId(Long subscriptionPlanId) {
		this.subscriptionPlanId = subscriptionPlanId;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public PaymentStatus getStatus() {
		return status;
	}

	public void setStatus(PaymentStatus status) {
		this.status = status;
	}

	public Approval getApproval() {
		return approval;
	}

	public void setApproval(Approval approval) {
		this.approval = approval;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public PlanType getPlanType() {
		return planType;
	}

	public void setPlanType(PlanType planType) {
		this.planType = planType;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	

}
