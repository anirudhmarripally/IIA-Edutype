package com.IIA.Models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.IIA.Helper.EnumCollections.IndustryType;
import com.IIA.Helper.EnumCollections.SpeakerAreas;
import com.IIA.Helper.EnumCollections.SpeakerFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "vendor")
public class Vendor {

	@Id
	private Long vendorId;

	private String name;
	private String phoneNumber;

	private String websiteLink;
	private String location;
	@Column(unique = true)
	private String doorNumber;
	private String addressLine;
	private String landMark;
	private String city;
	private String state;
	private Integer pincode;
	private byte[] blankCheque;
	private boolean blankChequeStatus;

	private String registeredName;
	private boolean registeredNameStatus;

	private String businessPlan;
	private boolean businessPlanStatus;

	private String type;
	private boolean typeStatus;

	private String ownerName;
	private boolean ownerNameStatus;

	@Column(unique = true)
	private String mobileNumber;
	private boolean mobileNumberStatus;

	private String email;
	private boolean emailStatus;

	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] aadharPhotoFront;
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] aadharPhotoBack;
	private String aadharNumber;
	private Boolean aadharNumberStatus = false;

	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] panCard;
	private String panCardNumber;
	private boolean panCardStatus = false;

	private String websiteName;
	private boolean websiteNameStatus;

	private String gstNumber;
	private boolean gstNumberStatus;

	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] registeredDocumentsFront;
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] registeredDocumentsBack;
	private boolean registeredDocumentsStatus;

	// Trade License
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] tradeLicense;
	private boolean tradeLicenseStatus;
	private LocalDate tradeLicenseStartDate;
	private LocalDate tradeLicenseEndDate;

	// FSSAI License
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] fssaiLicense;
	private boolean fssaiLicenseStatus;
	private LocalDate fssaiStartDate;
	private LocalDate fssaiEndDate;

	// Labour License
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] labourLicense;
	private boolean labourLicenseStatus;
	private LocalDate labourStartDate;
	private LocalDate labourEndDate;

	private String remarks;

	private String holderName;
	private String accountNumber;
	private String branchName;
	private String ifscCode;

	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] passbook;

	@Column(unique = true)
	private String userName;
	private String password;

	private String linkedIn;
	private String professionalTittle;
	private String company;
	private String bio;
	private SpeakerAreas areas;
	private String description;
	private SpeakerFormat format;
	private String speakerExperience;
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] profileImage;
	private IndustryType industryType;

	@OneToOne(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private VendorAboutUs aboutUs;

	@OneToOne(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	@JsonIgnore
	private VendorBanner vendorBanner;

	@OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private List<CourseProgram> coursePrograms = new ArrayList<>();

	@JsonProperty("companyLogo")
	public byte[] getCompanyLogo() {
		return (vendorBanner != null) ? vendorBanner.getCompanyLogo() : null;
	}

	@JsonProperty("banner")
	public byte[] getBanner() {
		return (vendorBanner != null) ? vendorBanner.getCompanyBanner() : null;
	}

	public Long getVendorId() {
		return vendorId;
	}

	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public String getRegisteredName() {
		return registeredName;
	}

	public void setRegisteredName(String registeredName) {
		this.registeredName = registeredName;
	}

	public String getWebsiteLink() {
		return websiteLink;
	}

	public void setWebsiteLink(String websiteLink) {
		this.websiteLink = websiteLink;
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

	public Integer getPincode() {
		return pincode;
	}

	public void setPincode(Integer pincode) {
		this.pincode = pincode;
	}

	public byte[] getBlankCheque() {
		return blankCheque;
	}

	public void setBlankCheque(byte[] blankCheque) {
		this.blankCheque = blankCheque;
	}

	public boolean isBlankChequeStatus() {
		return blankChequeStatus;
	}

	public void setBlankChequeStatus(boolean blankChequeStatus) {
		this.blankChequeStatus = blankChequeStatus;
	}

	public boolean isRegisteredNameStatus() {
		return registeredNameStatus;
	}

	public void setRegisteredNameStatus(boolean registeredNameStatus) {
		this.registeredNameStatus = registeredNameStatus;
	}

	public String getBusinessPlan() {
		return businessPlan;
	}

	public void setBusinessPlan(String businessPlan) {
		this.businessPlan = businessPlan;
	}

	public boolean isBusinessPlanStatus() {
		return businessPlanStatus;
	}

	public void setBusinessPlanStatus(boolean businessPlanStatus) {
		this.businessPlanStatus = businessPlanStatus;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public boolean isTypeStatus() {
		return typeStatus;
	}

	public void setTypeStatus(boolean typeStatus) {
		this.typeStatus = typeStatus;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public boolean isOwnerNameStatus() {
		return ownerNameStatus;
	}

	public void setOwnerNameStatus(boolean ownerNameStatus) {
		this.ownerNameStatus = ownerNameStatus;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public boolean isMobileNumberStatus() {
		return mobileNumberStatus;
	}

	public void setMobileNumberStatus(boolean mobileNumberStatus) {
		this.mobileNumberStatus = mobileNumberStatus;
	}

	public boolean isEmailStatus() {
		return emailStatus;
	}

	public void setEmailStatus(boolean emailStatus) {
		this.emailStatus = emailStatus;
	}

	public byte[] getAadharPhotoFront() {
		return aadharPhotoFront;
	}

	public void setAadharPhotoFront(byte[] aadharPhotoFront) {
		this.aadharPhotoFront = aadharPhotoFront;
	}

	public byte[] getAadharPhotoBack() {
		return aadharPhotoBack;
	}

	public void setAadharPhotoBack(byte[] aadharPhotoBack) {
		this.aadharPhotoBack = aadharPhotoBack;
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}

	public Boolean getAadharNumberStatus() {
		return aadharNumberStatus;
	}

	public void setAadharNumberStatus(Boolean aadharNumberStatus) {
		this.aadharNumberStatus = aadharNumberStatus;
	}

	public byte[] getPanCard() {
		return panCard;
	}

	public void setPanCard(byte[] panCard) {
		this.panCard = panCard;
	}

	public String getPanCardNumber() {
		return panCardNumber;
	}

	public void setPanCardNumber(String panCardNumber) {
		this.panCardNumber = panCardNumber;
	}

	public boolean isPanCardStatus() {
		return panCardStatus;
	}

	public void setPanCardStatus(boolean panCardStatus) {
		this.panCardStatus = panCardStatus;
	}

	public String getWebsiteName() {
		return websiteName;
	}

	public void setWebsiteName(String websiteName) {
		this.websiteName = websiteName;
	}

	public boolean isWebsiteNameStatus() {
		return websiteNameStatus;
	}

	public void setWebsiteNameStatus(boolean websiteNameStatus) {
		this.websiteNameStatus = websiteNameStatus;
	}

	public String getGstNumber() {
		return gstNumber;
	}

	public void setGstNumber(String gstNumber) {
		this.gstNumber = gstNumber;
	}

	public boolean isGstNumberStatus() {
		return gstNumberStatus;
	}

	public void setGstNumberStatus(boolean gstNumberStatus) {
		this.gstNumberStatus = gstNumberStatus;
	}

	public byte[] getRegisteredDocumentsFront() {
		return registeredDocumentsFront;
	}

	public void setRegisteredDocumentsFront(byte[] registeredDocumentsFront) {
		this.registeredDocumentsFront = registeredDocumentsFront;
	}

	public byte[] getRegisteredDocumentsBack() {
		return registeredDocumentsBack;
	}

	public void setRegisteredDocumentsBack(byte[] registeredDocumentsBack) {
		this.registeredDocumentsBack = registeredDocumentsBack;
	}

	public boolean isRegisteredDocumentsStatus() {
		return registeredDocumentsStatus;
	}

	public void setRegisteredDocumentsStatus(boolean registeredDocumentsStatus) {
		this.registeredDocumentsStatus = registeredDocumentsStatus;
	}

	public byte[] getTradeLicense() {
		return tradeLicense;
	}

	public void setTradeLicense(byte[] tradeLicense) {
		this.tradeLicense = tradeLicense;
	}

	public boolean isTradeLicenseStatus() {
		return tradeLicenseStatus;
	}

	public void setTradeLicenseStatus(boolean tradeLicenseStatus) {
		this.tradeLicenseStatus = tradeLicenseStatus;
	}

	public LocalDate getTradeLicenseStartDate() {
		return tradeLicenseStartDate;
	}

	public void setTradeLicenseStartDate(LocalDate tradeLicenseStartDate) {
		this.tradeLicenseStartDate = tradeLicenseStartDate;
	}

	public LocalDate getTradeLicenseEndDate() {
		return tradeLicenseEndDate;
	}

	public void setTradeLicenseEndDate(LocalDate tradeLicenseEndDate) {
		this.tradeLicenseEndDate = tradeLicenseEndDate;
	}

	public byte[] getFssaiLicense() {
		return fssaiLicense;
	}

	public void setFssaiLicense(byte[] fssaiLicense) {
		this.fssaiLicense = fssaiLicense;
	}

	public boolean isFssaiLicenseStatus() {
		return fssaiLicenseStatus;
	}

	public void setFssaiLicenseStatus(boolean fssaiLicenseStatus) {
		this.fssaiLicenseStatus = fssaiLicenseStatus;
	}

	public LocalDate getFssaiStartDate() {
		return fssaiStartDate;
	}

	public void setFssaiStartDate(LocalDate fssaiStartDate) {
		this.fssaiStartDate = fssaiStartDate;
	}

	public LocalDate getFssaiEndDate() {
		return fssaiEndDate;
	}

	public void setFssaiEndDate(LocalDate fssaiEndDate) {
		this.fssaiEndDate = fssaiEndDate;
	}

	public byte[] getLabourLicense() {
		return labourLicense;
	}

	public void setLabourLicense(byte[] labourLicense) {
		this.labourLicense = labourLicense;
	}

	public boolean isLabourLicenseStatus() {
		return labourLicenseStatus;
	}

	public void setLabourLicenseStatus(boolean labourLicenseStatus) {
		this.labourLicenseStatus = labourLicenseStatus;
	}

	public LocalDate getLabourStartDate() {
		return labourStartDate;
	}

	public void setLabourStartDate(LocalDate labourStartDate) {
		this.labourStartDate = labourStartDate;
	}

	public LocalDate getLabourEndDate() {
		return labourEndDate;
	}

	public void setLabourEndDate(LocalDate labourEndDate) {
		this.labourEndDate = labourEndDate;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public byte[] getPassbook() {
		return passbook;
	}

	public void setPassbook(byte[] passbook) {
		this.passbook = passbook;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public VendorBanner getVendorBanner() {
		return vendorBanner;
	}

	public void setVendorBanner(VendorBanner vendorBanner) {
		this.vendorBanner = vendorBanner;
	}

	public VendorAboutUs getAboutUs() {
		return aboutUs;
	}

	public void setAboutUs(VendorAboutUs aboutUs) {
		this.aboutUs = aboutUs;
	}

	public List<CourseProgram> getCoursePrograms() {
		return coursePrograms;
	}

	public void setCoursePrograms(List<CourseProgram> coursePrograms) {
		this.coursePrograms = coursePrograms;
	}

	public String getLinkedIn() {
		return linkedIn;
	}

	public void setLinkedIn(String linkedIn) {
		this.linkedIn = linkedIn;
	}

	public String getProfessionalTittle() {
		return professionalTittle;
	}

	public void setProfessionalTittle(String professionalTittle) {
		this.professionalTittle = professionalTittle;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}

	public SpeakerAreas getAreas() {
		return areas;
	}

	public void setAreas(SpeakerAreas areas) {
		this.areas = areas;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public SpeakerFormat getFormat() {
		return format;
	}

	public void setFormat(SpeakerFormat format) {
		this.format = format;
	}

	public String getSpeakerExperience() {
		return speakerExperience;
	}

	public void setSpeakerExperience(String speakerExperience) {
		this.speakerExperience = speakerExperience;
	}

	public byte[] getProfileImage() {
		return profileImage;
	}

	public void setProfileImage(byte[] profileImage) {
		this.profileImage = profileImage;
	}

	public IndustryType getIndustryType() {
		return industryType;
	}

	public void setIndustryType(IndustryType industryType) {
		this.industryType = industryType;
	}

	public Vendor(Long vendorId, String name, String phoneNumber, String websiteLink, String location,
			String doorNumber, String addressLine, String landMark, String city, String state, Integer pincode,
			byte[] blankCheque, boolean blankChequeStatus, String registeredName, boolean registeredNameStatus,
			String businessPlan, boolean businessPlanStatus, String type, boolean typeStatus, String ownerName,
			boolean ownerNameStatus, String mobileNumber, boolean mobileNumberStatus, String email, boolean emailStatus,
			byte[] aadharPhotoFront, byte[] aadharPhotoBack, String aadharNumber, Boolean aadharNumberStatus,
			byte[] panCard, String panCardNumber, boolean panCardStatus, String websiteName, boolean websiteNameStatus,
			String gstNumber, boolean gstNumberStatus, byte[] registeredDocumentsFront, byte[] registeredDocumentsBack,
			boolean registeredDocumentsStatus, byte[] tradeLicense, boolean tradeLicenseStatus,
			LocalDate tradeLicenseStartDate, LocalDate tradeLicenseEndDate, byte[] fssaiLicense,
			boolean fssaiLicenseStatus, LocalDate fssaiStartDate, LocalDate fssaiEndDate, byte[] labourLicense,
			boolean labourLicenseStatus, LocalDate labourStartDate, LocalDate labourEndDate, String remarks,
			String holderName, String accountNumber, String branchName, String ifscCode, byte[] passbook,
			String userName, String password, String linkedIn, String professionalTittle, String company, String bio,
			SpeakerAreas areas, String description, SpeakerFormat format, String speakerExperience, byte[] profileImage,
			IndustryType industryType, VendorAboutUs aboutUs, VendorBanner vendorBanner,
			List<CourseProgram> coursePrograms) {
		super();
		this.vendorId = vendorId;
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.websiteLink = websiteLink;
		this.location = location;
		this.doorNumber = doorNumber;
		this.addressLine = addressLine;
		this.landMark = landMark;
		this.city = city;
		this.state = state;
		this.pincode = pincode;
		this.blankCheque = blankCheque;
		this.blankChequeStatus = blankChequeStatus;
		this.registeredName = registeredName;
		this.registeredNameStatus = registeredNameStatus;
		this.businessPlan = businessPlan;
		this.businessPlanStatus = businessPlanStatus;
		this.type = type;
		this.typeStatus = typeStatus;
		this.ownerName = ownerName;
		this.ownerNameStatus = ownerNameStatus;
		this.mobileNumber = mobileNumber;
		this.mobileNumberStatus = mobileNumberStatus;
		this.email = email;
		this.emailStatus = emailStatus;
		this.aadharPhotoFront = aadharPhotoFront;
		this.aadharPhotoBack = aadharPhotoBack;
		this.aadharNumber = aadharNumber;
		this.aadharNumberStatus = aadharNumberStatus;
		this.panCard = panCard;
		this.panCardNumber = panCardNumber;
		this.panCardStatus = panCardStatus;
		this.websiteName = websiteName;
		this.websiteNameStatus = websiteNameStatus;
		this.gstNumber = gstNumber;
		this.gstNumberStatus = gstNumberStatus;
		this.registeredDocumentsFront = registeredDocumentsFront;
		this.registeredDocumentsBack = registeredDocumentsBack;
		this.registeredDocumentsStatus = registeredDocumentsStatus;
		this.tradeLicense = tradeLicense;
		this.tradeLicenseStatus = tradeLicenseStatus;
		this.tradeLicenseStartDate = tradeLicenseStartDate;
		this.tradeLicenseEndDate = tradeLicenseEndDate;
		this.fssaiLicense = fssaiLicense;
		this.fssaiLicenseStatus = fssaiLicenseStatus;
		this.fssaiStartDate = fssaiStartDate;
		this.fssaiEndDate = fssaiEndDate;
		this.labourLicense = labourLicense;
		this.labourLicenseStatus = labourLicenseStatus;
		this.labourStartDate = labourStartDate;
		this.labourEndDate = labourEndDate;
		this.remarks = remarks;
		this.holderName = holderName;
		this.accountNumber = accountNumber;
		this.branchName = branchName;
		this.ifscCode = ifscCode;
		this.passbook = passbook;
		this.userName = userName;
		this.password = password;
		this.linkedIn = linkedIn;
		this.professionalTittle = professionalTittle;
		this.company = company;
		this.bio = bio;
		this.areas = areas;
		this.description = description;
		this.format = format;
		this.speakerExperience = speakerExperience;
		this.profileImage = profileImage;
		this.industryType = industryType;
		this.aboutUs = aboutUs;
		this.vendorBanner = vendorBanner;
		this.coursePrograms = coursePrograms;
	}

	public Vendor() {
		super();
		// TODO Auto-generated constructor stub
	}

}
