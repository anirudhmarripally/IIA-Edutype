package com.IIA.Models;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class SuperAdminBilling {

	@Id
	private Long id = 1L;

	private BigDecimal platformCharges;
	private boolean platformChargesVisiblity = true;
	private BigDecimal commissionCharges;
	private boolean commissionChargesVisiblity = true;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public BigDecimal getPlatformCharges() {
		return platformCharges;
	}

	public void setPlatformCharges(BigDecimal platformCharges) {
		this.platformCharges = platformCharges;
	}

	public boolean isPlatformChargesVisiblity() {
		return platformChargesVisiblity;
	}

	public void setPlatformChargesVisiblity(boolean platformChargesVisiblity) {
		this.platformChargesVisiblity = platformChargesVisiblity;
	}

	public BigDecimal getCommissionCharges() {
		return commissionCharges;
	}

	public void setCommissionCharges(BigDecimal commissionCharges) {
		this.commissionCharges = commissionCharges;
	}

	public boolean isCommissionChargesVisiblity() {
		return commissionChargesVisiblity;
	}

	public void setCommissionChargesVisiblity(boolean commissionChargesVisiblity) {
		this.commissionChargesVisiblity = commissionChargesVisiblity;
	}

	public SuperAdminBilling(Long id, BigDecimal platformCharges, boolean platformChargesVisiblity,
			BigDecimal commissionCharges, boolean commissionChargesVisiblity) {
		super();
		this.id = id;
		this.platformCharges = platformCharges;
		this.platformChargesVisiblity = platformChargesVisiblity;
		this.commissionCharges = commissionCharges;
		this.commissionChargesVisiblity = commissionChargesVisiblity;
	}

	public SuperAdminBilling() {
		super();
		// TODO Auto-generated constructor stub
	}

}
