package com.IIA.Models;

import java.time.LocalDate;

import com.IIA.Helper.EnumCollections.CertificateStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;

@Entity
public class CourseCertificate {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long userId;
	private Long vendorId;
	private Long courseId;

	private String name;
	private String email;
	private String phoneNumber;

//    private String certificateUrl; // Path to the certificate PDF/Img
	private LocalDate issuedDate;

	@Enumerated(EnumType.STRING)
	private CertificateStatus status; // ISSUED, REVOKED

	private String certificateTittle;
	@Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte[] certificatePdf;

	@ManyToOne(fetch = FetchType.LAZY)
	@JsonIgnore
	private CourseRegisterItem courseRegisterItem;

	@JsonProperty("courseName")
	public String getCourseName() {
		return courseRegisterItem != null ? courseRegisterItem.getCourseName() : null;
	}
	@JsonProperty("vendorName")
	public String getVendorName() {
		return courseRegisterItem != null ? courseRegisterItem.getVendorName() : null;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getVendorId() {
		return vendorId;
	}

	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public LocalDate getIssuedDate() {
		return issuedDate;
	}

	public void setIssuedDate(LocalDate issuedDate) {
		this.issuedDate = issuedDate;
	}

	public CertificateStatus getStatus() {
		return status;
	}

	public void setStatus(CertificateStatus status) {
		this.status = status;
	}

	public byte[] getCertificatePdf() {
		return certificatePdf;
	}

	public void setCertificatePdf(byte[] certificatePdf) {
		this.certificatePdf = certificatePdf;
	}

	public CourseRegisterItem getCourseRegisterItem() {
		return courseRegisterItem;
	}

	public void setCourseRegisterItem(CourseRegisterItem courseRegisterItem) {
		this.courseRegisterItem = courseRegisterItem;
	}

	public String getCertificateTittle() {
		return certificateTittle;
	}

	public void setCertificateTittle(String certificateTittle) {
		this.certificateTittle = certificateTittle;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public CourseCertificate(Long id, Long userId, Long vendorId, Long courseId, String name, String email,
			String phoneNumber, LocalDate issuedDate, CertificateStatus status, String certificateTittle,
			byte[] certificatePdf, CourseRegisterItem courseRegisterItem) {
		super();
		this.id = id;
		this.userId = userId;
		this.vendorId = vendorId;
		this.courseId = courseId;
		this.name = name;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.issuedDate = issuedDate;
		this.status = status;
		this.certificateTittle = certificateTittle;
		this.certificatePdf = certificatePdf;
		this.courseRegisterItem = courseRegisterItem;
	}

	public CourseCertificate() {
		super();
		// TODO Auto-generated constructor stub
	}

}
