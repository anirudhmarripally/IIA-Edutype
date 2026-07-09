package com.IIA.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "VendorAboutUs")
public class VendorAboutUs {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private Long aboutUsId;
	@Lob
	@Column(columnDefinition = "TEXT")
	private String aboutUs;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] image;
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

	private String mission;
	private String vision;

	@OneToOne
	@JoinColumn(name = "vendor_id", unique = true, nullable = false)
	@JsonIgnore
	private Vendor vendor;

	@JsonProperty("vendorId")
	public Long getVendorId() {
		return vendor!=null ? vendor.getVendorId() : null;
	}
	public Vendor getVendor() {
		return vendor;
	}

	public void setVendor(Vendor vendor) {
		this.vendor = vendor;
	}

	public Long getAboutUsId() {
		return aboutUsId;
	}

	public void setAboutUsId(Long aboutUsId) {
		this.aboutUsId = aboutUsId;
	}

	public String getAboutUs() {
		return aboutUs;
	}

	public void setAboutUs(String aboutUs) {
		this.aboutUs = aboutUs;
	}

	public byte[] getImage() {
		return image;
	}

	public void setImage(byte[] image) {
		this.image = image;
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

	public VendorAboutUs(Long aboutUsId, String aboutUs, byte[] image, byte[] image1, byte[] image2, byte[] image3,
			byte[] image4, String mission, String vision, Vendor vendor) {
		super();
		this.aboutUsId = aboutUsId;
		this.aboutUs = aboutUs;
		this.image = image;
		this.image1 = image1;
		this.image2 = image2;
		this.image3 = image3;
		this.image4 = image4;
		this.mission = mission;
		this.vision = vision;
		this.vendor = vendor;
	}

	public VendorAboutUs() {
		super();
		// TODO Auto-generated constructor stub
	}

}
