package com.IIA.Models;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "super_admin_profile")
public class SuperAdminProfile {

	@Id
	private Long id= 1L;

	private String ownerName;
	private String companyName;
	private String phoneNumber;
	private String email;
	private String panNumber;
	@Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte[] panImage;
	private String aadharNumber;
	@Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte[] aadharImage;
	private String cinNumber;
	private String gstNumber;
	private String tradeLicenseNumber;
	@Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte[] tradeLicenseDocument;
	private LocalDate tradeStartDate;
	private LocalDate tradeEndDate;
	private String holderName;
	private String accountNumber;
	private String branchName;
	private String bankName;
	private String ifscCode;
	private String location;
	private String doorNumber;
	private String addressLine;
	private String landMark;
	private String city;
	private String state;
	private String stateCode;
	private String district;
	private String pincode;

	@OneToOne
	@JsonIgnore
	private AdminUser adminUser;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPanNumber() {
		return panNumber;
	}

	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}

	public byte[] getPanImage() {
		return panImage;
	}

	public void setPanImage(byte[] panImage) {
		this.panImage = panImage;
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}

	public byte[] getAadharImage() {
		return aadharImage;
	}

	public void setAadharImage(byte[] aadharImage) {
		this.aadharImage = aadharImage;
	}

	public String getCinNumber() {
		return cinNumber;
	}

	public void setCinNumber(String cinNumber) {
		this.cinNumber = cinNumber;
	}

	public String getGstNumber() {
		return gstNumber;
	}

	public void setGstNumber(String gstNumber) {
		this.gstNumber = gstNumber;
	}

	public String getTradeLicenseNumber() {
		return tradeLicenseNumber;
	}

	public void setTradeLicenseNumber(String tradeLicenseNumber) {
		this.tradeLicenseNumber = tradeLicenseNumber;
	}

	public byte[] getTradeLicenseDocument() {
		return tradeLicenseDocument;
	}

	public void setTradeLicenseDocument(byte[] tradeLicenseDocument) {
		this.tradeLicenseDocument = tradeLicenseDocument;
	}

	public LocalDate getTradeStartDate() {
		return tradeStartDate;
	}

	public void setTradeStartDate(LocalDate tradeStartDate) {
		this.tradeStartDate = tradeStartDate;
	}

	public LocalDate getTradeEndDate() {
		return tradeEndDate;
	}

	public void setTradeEndDate(LocalDate tradeEndDate) {
		this.tradeEndDate = tradeEndDate;
	}

	public String getHolderName() {
		return holderName;
	}

	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getDoorNumber() {
		return doorNumber;
	}

	public void setDoorNumber(String doorNumber) {
		this.doorNumber = doorNumber;
	}

	public String getAddressLine() {
		return addressLine;
	}

	public void setAddressLine(String addressLine) {
		this.addressLine = addressLine;
	}

	public String getLandMark() {
		return landMark;
	}

	public void setLandMark(String landMark) {
		this.landMark = landMark;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getStateCode() {
		return stateCode;
	}

	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public AdminUser getAdminUser() {
		return adminUser;
	}

	public void setAdminUser(AdminUser adminUser) {
		this.adminUser = adminUser;
	}

	public SuperAdminProfile(Long id, String ownerName, String companyName, String phoneNumber, String email,
			String panNumber, byte[] panImage, String aadharNumber, byte[] aadharImage, String cinNumber,
			String gstNumber, String tradeLicenseNumber, byte[] tradeLicenseDocument, LocalDate tradeStartDate,
			LocalDate tradeEndDate, String holderName, String accountNumber, String branchName, String bankName,
			String ifscCode, String location, String doorNumber, String addressLine, String landMark, String city,
			String state, String stateCode, String district, String pincode, AdminUser adminUser) {
		super();
		this.id = id;
		this.ownerName = ownerName;
		this.companyName = companyName;
		this.phoneNumber = phoneNumber;
		this.email = email;
		this.panNumber = panNumber;
		this.panImage = panImage;
		this.aadharNumber = aadharNumber;
		this.aadharImage = aadharImage;
		this.cinNumber = cinNumber;
		this.gstNumber = gstNumber;
		this.tradeLicenseNumber = tradeLicenseNumber;
		this.tradeLicenseDocument = tradeLicenseDocument;
		this.tradeStartDate = tradeStartDate;
		this.tradeEndDate = tradeEndDate;
		this.holderName = holderName;
		this.accountNumber = accountNumber;
		this.branchName = branchName;
		this.bankName = bankName;
		this.ifscCode = ifscCode;
		this.location = location;
		this.doorNumber = doorNumber;
		this.addressLine = addressLine;
		this.landMark = landMark;
		this.city = city;
		this.state = state;
		this.stateCode = stateCode;
		this.district = district;
		this.pincode = pincode;
		this.adminUser = adminUser;
	}

	public SuperAdminProfile() {
		super();
		// TODO Auto-generated constructor stub
	}

}
