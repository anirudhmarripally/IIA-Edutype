package com.IIA.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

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
import jakarta.persistence.Table;

@Entity
@Table(name = "vendor_banner")
public class VendorBanner {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long bannerId;

	private String companyName;
	private String establishedYear;
	private String whatsappLink;
	private String instagramLink;
	private String facebookLink;
	private String twitterLink;

	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "LONGBLOB")
	private byte[] companyLogo;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] companyBanner;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] whatsappImage;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] instagramImage;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] facebookImage;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] twitterImage;

	@OneToOne
	@JoinColumn(name = "vendor_id", unique = true, nullable = false)
	@JsonIgnore
	private Vendor vendor;

	@JsonProperty("vendorId")
	public Long getVendorId() {
		return vendor != null ? vendor.getVendorId() : null;
	}
	public Long getBannerId() {
		return bannerId;
	}

	public void setBannerId(Long bannerId) {
		this.bannerId = bannerId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getEstablishedYear() {
		return establishedYear;
	}

	public void setEstablishedYear(String establishedYear) {
		this.establishedYear = establishedYear;
	}

	public String getWhatsappLink() {
		return whatsappLink;
	}

	public void setWhatsappLink(String whatsappLink) {
		this.whatsappLink = whatsappLink;
	}

	public String getInstagramLink() {
		return instagramLink;
	}

	public void setInstagramLink(String instagramLink) {
		this.instagramLink = instagramLink;
	}

	public String getFacebookLink() {
		return facebookLink;
	}

	public void setFacebookLink(String facebookLink) {
		this.facebookLink = facebookLink;
	}

	public String getTwitterLink() {
		return twitterLink;
	}

	public void setTwitterLink(String twitterLink) {
		this.twitterLink = twitterLink;
	}

	public byte[] getCompanyLogo() {
		return companyLogo;
	}

	public void setCompanyLogo(byte[] companyLogo) {
		this.companyLogo = companyLogo;
	}

	public byte[] getCompanyBanner() {
		return companyBanner;
	}

	public void setCompanyBanner(byte[] companyBanner) {
		this.companyBanner = companyBanner;
	}

	public byte[] getWhatsappImage() {
		return whatsappImage;
	}

	public void setWhatsappImage(byte[] whatsappImage) {
		this.whatsappImage = whatsappImage;
	}

	public byte[] getInstagramImage() {
		return instagramImage;
	}

	public void setInstagramImage(byte[] instagramImage) {
		this.instagramImage = instagramImage;
	}

	public byte[] getFacebookImage() {
		return facebookImage;
	}

	public void setFacebookImage(byte[] facebookImage) {
		this.facebookImage = facebookImage;
	}

	public byte[] getTwitterImage() {
		return twitterImage;
	}

	public void setTwitterImage(byte[] twitterImage) {
		this.twitterImage = twitterImage;
	}

	public Vendor getVendor() {
		return vendor;
	}

	public void setVendor(Vendor vendor) {
		this.vendor = vendor;
	}

	public VendorBanner(Long bannerId, String companyName, String establishedYear, String whatsappLink,
			String instagramLink, String facebookLink, String twitterLink, byte[] companyLogo, byte[] companyBanner,
			byte[] whatsappImage, byte[] instagramImage, byte[] facebookImage, byte[] twitterImage, Vendor vendor) {
		super();
		this.bannerId = bannerId;
		this.companyName = companyName;
		this.establishedYear = establishedYear;
		this.whatsappLink = whatsappLink;
		this.instagramLink = instagramLink;
		this.facebookLink = facebookLink;
		this.twitterLink = twitterLink;
		this.companyLogo = companyLogo;
		this.companyBanner = companyBanner;
		this.whatsappImage = whatsappImage;
		this.instagramImage = instagramImage;
		this.facebookImage = facebookImage;
		this.twitterImage = twitterImage;
		this.vendor = vendor;
	}

	public VendorBanner() {
		super();
		// TODO Auto-generated constructor stub
	}

}
