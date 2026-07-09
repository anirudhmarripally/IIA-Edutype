package com.IIA.Models;

import java.util.List;

import com.IIA.Helper.EnumCollections.CourseIndustryType;
import com.IIA.Helper.EnumCollections.ProgramType;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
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
import jakarta.persistence.OneToMany;

@Entity
public class VendorCategory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String categoryName;
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] categoryImage;
	private Long vendorId;
	@Enumerated(EnumType.STRING)
	private ProgramType programType;
	@Enumerated(EnumType.STRING)
	private CourseIndustryType industryType;

	@OneToMany(mappedBy = "vendorCategory", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonIgnore
	private List<CourseProgram> courseProgram;

	@ManyToOne
	@JsonIgnore
	private CourseCategory courseCategory;

//	public CourseCategory getCourseCategory() {
//		return courseCategory;
//	}
//
//	public void setCourseCategory(CourseCategory courseCategory) {
//		this.courseCategory = courseCategory;
//	}

	public Long getId() {
		return id;
	}

	public ProgramType getProgramType() {
		return programType;
	}

	public void setProgramType(ProgramType programType) {
		this.programType = programType;
	}

	public CourseIndustryType getIndustryType() {
		return industryType;
	}

	public void setIndustryType(CourseIndustryType industryType) {
		this.industryType = industryType;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public byte[] getCategoryImage() {
		return categoryImage;
	}

	public void setCategoryImage(byte[] categoryImage) {
		this.categoryImage = categoryImage;
	}

	public Long getVendorId() {
		return vendorId;
	}

	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
	}

	public List<CourseProgram> getCourseProgram() {
		return courseProgram;
	}

	public void setCourseProgram(List<CourseProgram> courseProgram) {
		this.courseProgram = courseProgram;
	}

	public CourseCategory getCourseCategory() {
		return courseCategory;
	}

	public void setCourseCategory(CourseCategory courseCategory) {
		this.courseCategory = courseCategory;
	}

	public VendorCategory(Long id, String categoryName, byte[] categoryImage, Long vendorId, ProgramType programType,
			CourseIndustryType industryType, List<CourseProgram> courseProgram, CourseCategory courseCategory) {
		super();
		this.id = id;
		this.categoryName = categoryName;
		this.categoryImage = categoryImage;
		this.vendorId = vendorId;
		this.programType = programType;
		this.industryType = industryType;
		this.courseProgram = courseProgram;
		this.courseCategory = courseCategory;
	}

	public VendorCategory() {
		super();
		// TODO Auto-generated constructor stub
	}

}
