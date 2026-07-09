package com.IIA.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;

@Entity
public class SuperAdminGallery {

	@Id
	private Long id;

	private String tittle;
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] image;

	@ManyToOne
	@JsonIgnore
	private AdminUser adminUser;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTittle() {
		return tittle;
	}

	public void setTittle(String tittle) {
		this.tittle = tittle;
	}

	public byte[] getImage() {
		return image;
	}

	public void setImage(byte[] image) {
		this.image = image;
	}

	public AdminUser getAdminUser() {
		return adminUser;
	}

	public void setAdminUser(AdminUser adminUser) {
		this.adminUser = adminUser;
	}

	public SuperAdminGallery(Long id, String tittle, byte[] image, AdminUser adminUser) {
		super();
		this.id = id;
		this.tittle = tittle;
		this.image = image;
		this.adminUser = adminUser;
	}

	public SuperAdminGallery() {
		super();
		// TODO Auto-generated constructor stub
	}

}
