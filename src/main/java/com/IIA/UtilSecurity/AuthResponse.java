package com.IIA.UtilSecurity;

import com.IIA.Helper.EnumCollections.PlanType;

public class AuthResponse {

    private String token;
    private Long vendorId;
    private String role; // 🔄 Changed from RoleEnum to String
    private PlanType planType;
//    private EmployeRole employeRole;
//    private Set<BusinessModule> businessModules = new HashSet<>();

    
    public AuthResponse() {
    }

    

    public String getToken() {
		return token;
	}



	public void setToken(String token) {
		this.token = token;
	}



	public Long getVendorId() {
		return vendorId;
	}



	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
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



	public AuthResponse(String token, Long vendorId, String role, PlanType planType) {
	super();
	this.token = token;
	this.vendorId = vendorId;
	this.role = role;
	this.planType = planType;
   }
}
