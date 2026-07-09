package com.IIA.Models;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class CourseRegisterItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long courseId;
	private String courseName;

	private BigDecimal price;
	private BigDecimal gst;
	private BigDecimal total;
	private Long vendorId;
	private String vendorName;
//	private BigDecimal platformCharges;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "course_register_id")
	@JsonBackReference
	private CourseRegister courseRegister;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public BigDecimal getGst() {
		return gst;
	}

	public void setGst(BigDecimal gst) {
		this.gst = gst;
	}

	public BigDecimal getTotal() {
		return total;
	}

	public void setTotal(BigDecimal total) {
		this.total = total;
	}

	public CourseRegister getCourseRegister() {
		return courseRegister;
	}

	public void setCourseRegister(CourseRegister courseRegister) {
		this.courseRegister = courseRegister;
	}

	public Long getVendorId() {
		return vendorId;
	}

	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public CourseRegisterItem(Long id, Long courseId, String courseName, BigDecimal price, BigDecimal gst,
			BigDecimal total, Long vendorId, String vendorName, CourseRegister courseRegister) {
		super();
		this.id = id;
		this.courseId = courseId;
		this.courseName = courseName;
		this.price = price;
		this.gst = gst;
		this.total = total;
		this.vendorId = vendorId;
		this.vendorName = vendorName;
		this.courseRegister = courseRegister;
	}

	public CourseRegisterItem() {
		super();
		// TODO Auto-generated constructor stub
	}

}
