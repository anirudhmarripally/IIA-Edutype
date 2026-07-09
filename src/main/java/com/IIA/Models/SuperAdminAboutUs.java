package com.IIA.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToOne;

@Entity
public class SuperAdminAboutUs {

	@Id
	@GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	private Long id;

	private String aboutUsText;
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] aboutUsImage;

	private String mission;
	private String vision;

	@OneToOne
//	@JoinColumn(name = "admin_user_id", unique = true, nullable = false, referencedColumnName = "id", insertable = false, updatable = false)
	@JsonIgnore
	private AdminUser adminUser;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAboutUsText() {
		return aboutUsText;
	}

	public void setAboutUsText(String aboutUsText) {
		this.aboutUsText = aboutUsText;
	}

	public byte[] getAboutUsImage() {
		return aboutUsImage;
	}

	public void setAboutUsImage(byte[] aboutUsImage) {
		this.aboutUsImage = aboutUsImage;
	}

	public AdminUser getAdminUser() {
		return adminUser;
	}

	public void setAdminUser(AdminUser adminUser) {
		this.adminUser = adminUser;
	}

	public String getMission() {
		return mission;
	}

	public void setMission(String mission) {
		this.mission = mission;
	}

	public String getVision() {
		return vision;
	}

	public void setVision(String vision) {
		this.vision = vision;
	}

	public SuperAdminAboutUs(Long id, String aboutUsText, byte[] aboutUsImage, String mission, String vision,
			AdminUser adminUser) {
		super();
		this.id = id;
		this.aboutUsText = aboutUsText;
		this.aboutUsImage = aboutUsImage;
		this.mission = mission;
		this.vision = vision;
		this.adminUser = adminUser;
	}

	public SuperAdminAboutUs() {
		super();
		// TODO Auto-generated constructor stub
	}

}
