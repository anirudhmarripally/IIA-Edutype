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
import jakarta.persistence.OneToMany;

@Entity
public class CourseCategory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String categoryName;
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] categoryImage;
	private Long adminId;
	@Enumerated(EnumType.STRING)
	private ProgramType programType;
	@Enumerated(EnumType.STRING)
	private CourseIndustryType industryType;

//	@OneToMany(mappedBy = "courseCategory", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//	@JsonIgnore
//	private List<CourseProgram> courseProgram;
	@OneToMany(mappedBy = "courseCategory", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonIgnore
	private List<VendorCategory> vendorCategories;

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

	public Long getId() {
		return id;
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

	public Long getAdminId() {
		return adminId;
	}

	public void setAdminId(Long adminId) {
		this.adminId = adminId;
	}

	public List<VendorCategory> getVendorCategories() {
		return vendorCategories;
	}

	public void setVendorCategories(List<VendorCategory> vendorCategories) {
		this.vendorCategories = vendorCategories;
	}

	public CourseCategory(Long id, String categoryName, byte[] categoryImage, Long adminId, ProgramType programType,
			CourseIndustryType industryType, List<VendorCategory> vendorCategories) {
		super();
		this.id = id;
		this.categoryName = categoryName;
		this.categoryImage = categoryImage;
		this.adminId = adminId;
		this.programType = programType;
		this.industryType = industryType;
		this.vendorCategories = vendorCategories;
	}

	public CourseCategory() {
		super();
		// TODO Auto-generated constructor stub
	}

}
