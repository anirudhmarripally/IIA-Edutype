package com.IIA.UtilSecurity;

import com.IIA.Helper.EnumCollections.PlanType;

public class EmployeeAuthResponse {
	
	private Long vendorId;
	private String token;
	private Long parentId;
	private String role;
	private PlanType planType;

	public EmployeeAuthResponse(String token, Long vendorId, Long parentId, String role, PlanType planType) {

		this.token = token;
		this.vendorId = vendorId;
		this.parentId = parentId;
		this.role = role;
		this.planType = planType;
	}

	public EmployeeAuthResponse() {
		// TODO Auto-generated constructor stub
	}

	public Long getVendorId() {
		return vendorId;
	}

	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public Long getParentId() {
		return parentId;
	}

	public void setParentId(Long parentId) {
		this.parentId = parentId;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public PlanType getPlanType() {
		return planType;
	}

	public void setPlanType(PlanType planType) {
		this.planType = planType;
	}
	

	
}
