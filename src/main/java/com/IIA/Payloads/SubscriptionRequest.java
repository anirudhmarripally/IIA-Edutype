package com.IIA.Payloads;

public class SubscriptionRequest {
    private Long vendorId;
    private Long subscriptionPlanId;
    private Long paymentId;
    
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
	public Long getPaymentId() {
		return paymentId;
	}
	public void setPaymentId(Long paymentId) {
		this.paymentId = paymentId;
	}
	public SubscriptionRequest(Long vendorId, Long subscriptionPlanId, Long paymentId) {
		super();
		this.vendorId = vendorId;
		this.subscriptionPlanId = subscriptionPlanId;
		this.paymentId = paymentId;
	}
	public SubscriptionRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
    
}