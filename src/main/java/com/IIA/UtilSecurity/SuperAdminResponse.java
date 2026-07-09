package com.IIA.UtilSecurity;

public class SuperAdminResponse {
	private String token;
	private Long id;
	private String role;
	
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public SuperAdminResponse(String token, Long id, String role) {
		super();
		this.token = token;
		this.id = id;
		this.role = role;
	}
	public SuperAdminResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
