package com.IIA.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToOne;

@Entity
public class SuperAdminBanner {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] banner;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] image1;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] image2;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] image3;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] image4;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] companyLogo;
	private String description;
	private String companyName;
	private String year;

	@OneToOne
	@JoinColumn(name = "admin_user_id", unique = true, nullable = false)
	@JsonIgnore
	private AdminUser adminUser;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public byte[] getBanner() {
		return banner;
	}

	public void setBanner(byte[] banner) {
		this.banner = banner;
	}

	public byte[] getImage1() {
		return image1;
	}

	public void setImage1(byte[] image1) {
		this.image1 = image1;
	}

	public byte[] getImage2() {
		return image2;
	}

	public void setImage2(byte[] image2) {
		this.image2 = image2;
	}

	public byte[] getImage3() {
		return image3;
	}

	public void setImage3(byte[] image3) {
		this.image3 = image3;
	}

	public byte[] getImage4() {
		return image4;
	}

	public void setImage4(byte[] image4) {
		this.image4 = image4;
	}

	public byte[] getCompanyLogo() {
		return companyLogo;
	}

	public void setCompanyLogo(byte[] companyLogo) {
		this.companyLogo = companyLogo;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public AdminUser getAdminUser() {
		return adminUser;
	}

	public void setAdminUser(AdminUser adminUser) {
		this.adminUser = adminUser;
	}

	public SuperAdminBanner(Long id, byte[] banner, byte[] image1, byte[] image2, byte[] image3, byte[] image4,
			byte[] companyLogo, String description, String companyName, String year, AdminUser adminUser) {
		super();
		this.id = id;
		this.banner = banner;
		this.image1 = image1;
		this.image2 = image2;
		this.image3 = image3;
		this.image4 = image4;
		this.companyLogo = companyLogo;
		this.description = description;
		this.companyName = companyName;
		this.year = year;
		this.adminUser = adminUser;
	}

	public SuperAdminBanner() {
		super();
		// TODO Auto-generated constructor stub
	}

}
