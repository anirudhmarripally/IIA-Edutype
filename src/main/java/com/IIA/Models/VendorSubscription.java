package com.IIA.Models;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.IIA.Helper.EnumCollections.PlanType;
import com.IIA.Helper.EnumCollections.SubscriptionStatus;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "vendor_subscription")
public class VendorSubscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "vendor_enquiry_id", referencedColumnName = "vendorId")
    private VendorEnquiry vendorEnquiry;

    
    @ManyToOne
    @JoinColumn(name = "subscription_plan_id", nullable = false)
    private SubscriptionPlan subscriptionPlan;

    @Enumerated(EnumType.STRING)
    private SubscriptionStatus status;
    
    @OneToOne
    @JoinColumn(name = "payment_id", nullable = false)
    @JsonManagedReference
    private Payment payment;

    private LocalDateTime startDate;
    private LocalDateTime endDate;
    
    private LocalDate pausedOn;         // ✅ When paused
    private LocalDate resumedOn;        // Optional: when resumed
    private Long remainingDays; 
    
    public boolean isActive() {
        return endDate != null && endDate.isAfter(LocalDateTime.now());
    }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(endDate);
    }
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}


	public PlanType getPlanType() {
		return (subscriptionPlan !=null) ? subscriptionPlan.getPlanType() : null;
	}
	

	public VendorEnquiry getVendorEnquiry() {
		return vendorEnquiry;
	}

	public void setVendorEnquiry(VendorEnquiry vendorEnquiry) {
		this.vendorEnquiry = vendorEnquiry;
	}

	public SubscriptionPlan getSubscriptionPlan() {
		return subscriptionPlan;
	}

	public void setSubscriptionPlan(SubscriptionPlan subscriptionPlan) {
		this.subscriptionPlan = subscriptionPlan;
	}

	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	public LocalDateTime getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDateTime startDate) {
		this.startDate = startDate;
	}

	public LocalDateTime getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDateTime endDate) {
		this.endDate = endDate;
	}

	

	public SubscriptionStatus getStatus() {
		return status;
	}

	public void setStatus(SubscriptionStatus status) {
		this.status = status;
	}

	

	public LocalDate getPausedOn() {
		return pausedOn;
	}

	public void setPausedOn(LocalDate pausedOn) {
		this.pausedOn = pausedOn;
	}

	public LocalDate getResumedOn() {
		return resumedOn;
	}

	public void setResumedOn(LocalDate resumedOn) {
		this.resumedOn = resumedOn;
	}

	public Long getRemainingDays() {
		return remainingDays;
	}

	public void setRemainingDays(Long remainingDays) {
		this.remainingDays = remainingDays;
	}

	

	public VendorSubscription(Long id, VendorEnquiry vendorEnquiry, SubscriptionPlan subscriptionPlan,
			SubscriptionStatus status, Payment payment, LocalDateTime startDate, LocalDateTime endDate,
			LocalDate pausedOn, LocalDate resumedOn, Long remainingDays) {
		super();
		this.id = id;
		this.vendorEnquiry = vendorEnquiry;
		this.subscriptionPlan = subscriptionPlan;
		this.status = status;
		this.payment = payment;
		this.startDate = startDate;
		this.endDate = endDate;
		this.pausedOn = pausedOn;
		this.resumedOn = resumedOn;
		this.remainingDays = remainingDays;
	}

	public VendorSubscription() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}

