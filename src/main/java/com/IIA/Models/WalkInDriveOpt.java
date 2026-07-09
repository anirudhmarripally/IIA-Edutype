package com.IIA.Models;

import com.IIA.Helper.EnumCollections.ProgramType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;

@Entity
public class WalkInDriveOpt {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long userId;
	private Long vendorId;
	private Long courseId;
	private String name;
	private String phoneNumber;
	private String email;
	private String message;
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] resume;
	private ProgramType programType;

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

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public byte[] getResume() {
		return resume;
	}

	public void setResume(byte[] resume) {
		this.resume = resume;
	}

	public ProgramType getProgramType() {
		return programType;
	}

	public void setProgramType(ProgramType programType) {
		this.programType = programType;
	}

	public WalkInDriveOpt(Long id, Long userId, Long vendorId, Long courseId, String name, String phoneNumber,
			String email, String message, byte[] resume, ProgramType programType) {
		super();
		this.id = id;
		this.userId = userId;
		this.vendorId = vendorId;
		this.courseId = courseId;
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.email = email;
		this.message = message;
		this.resume = resume;
		this.programType = programType;
	}

	public WalkInDriveOpt() {
		super();
		// TODO Auto-generated constructor stub
	}

}
