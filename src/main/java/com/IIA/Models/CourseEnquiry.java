package com.IIA.Models;

import java.time.LocalDateTime;

import com.IIA.Helper.EnumCollections.ProgramType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class CourseEnquiry {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long userId;

	private String email;
	private String name;
	private String phoneNumber;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "course_id")
	private CourseProgram course;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "vendor_id")
	@JsonIgnore
	private Vendor vendor;

	@Column(columnDefinition = "TEXT")
	private String message;

	private LocalDateTime createdAt = LocalDateTime.now();

	private Boolean resolved = false;

	@Column(columnDefinition = "TEXT")
	private String vendorResponse;

	@JsonProperty("course")
	public String getTittle() {
		return course != null ? course.getTitle() : null;
	}

	@JsonProperty("programType")
	public ProgramType getProgramType() {
		return course != null ? course.getVendorCategory().getProgramType() : null;
	}

	@JsonProperty("courseId")
	public Long getCourseId() {
		return course != null ? course.getId() : 0;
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

	public CourseProgram getCourse() {
		return course;
	}

	public void setCourse(CourseProgram course) {
		this.course = course;
	}

	public Vendor getVendor() {
		return vendor;
	}

	public void setVendor(Vendor vendor) {
		this.vendor = vendor;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Boolean getResolved() {
		return resolved;
	}

	public void setResolved(Boolean resolved) {
		this.resolved = resolved;
	}

	public String getVendorResponse() {
		return vendorResponse;
	}

	public void setVendorResponse(String vendorResponse) {
		this.vendorResponse = vendorResponse;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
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

	public CourseEnquiry(Long id, Long userId, String email, String name, String phoneNumber, CourseProgram course,
			Vendor vendor, String message, LocalDateTime createdAt, Boolean resolved, String vendorResponse) {
		super();
		this.id = id;
		this.userId = userId;
		this.email = email;
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.course = course;
		this.vendor = vendor;
		this.message = message;
		this.createdAt = createdAt;
		this.resolved = resolved;
		this.vendorResponse = vendorResponse;
	}

	public CourseEnquiry() {
		super();
		// TODO Auto-generated constructor stub
	}

}
