package com.IIA.Models;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.IIA.Helper.EnumCollections.CourseLanguage;
import com.IIA.Helper.EnumCollections.CourseRegistrationStatus;
import com.IIA.Helper.EnumCollections.SpeakerAreas;
import com.IIA.Helper.EnumCollections.SpeakerFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Basic;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class CourseProgram {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

//	@Enumerated
//	private ProgramType programType;
	private String title;
	@Lob
	@Column(columnDefinition = "LONGTEXT")
	private String description;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "LONGBLOB")
	private byte[] descriptionImage;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "LONGBLOB")
	private byte[] descriptionVideo;
	private BigDecimal price;

	private String mode;

	private LocalDate startDate;
	private LocalDate endDate;
	private String duration;
//	private Long vendorId;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "LONGBLOB")
	private byte[] companyLogo;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "LONGBLOB")
	private byte[] brochureFile;
	private String experience;
	@Column(columnDefinition = "LONGTEXT")
	private String skills;
	private String location;
	private CourseRegistrationStatus registrationStatus;
	private LocalTime startTime;
	private LocalTime endTime;
	@Enumerated(EnumType.STRING)
	@CollectionTable(name = "course_language", joinColumns = @JoinColumn(name = "id"))
	@Column(name = "language")
	private Set<CourseLanguage> language = new HashSet<>();

	private BigDecimal gst = new BigDecimal("0.18");

	@ManyToOne(fetch = FetchType.LAZY)
	@JsonIgnore
//	@JoinColumn(name = "vendor_id", nullable = false)
	private Vendor vendor;

	@ManyToOne
	@JoinColumn(name = "category_id", nullable = false)
//	@JsonIgnore
	private VendorCategory vendorCategory;

	@OneToMany(mappedBy = "courseProgram", cascade = jakarta.persistence.CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private List<CourseCurriculum> curriculums = new ArrayList<>();

	@OneToMany(mappedBy = "courseProgram", cascade = jakarta.persistence.CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private List<CourseWhoToAttend> toAttends = new ArrayList<>();

	@OneToMany(mappedBy = "courseProgram", cascade = jakarta.persistence.CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private List<CourseWhyToAttend> whyToAttends = new ArrayList<>();

	@OneToMany(mappedBy = "courseProgram", cascade = jakarta.persistence.CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private List<CourseWhatYouGain> gains = new ArrayList<>();

	@JsonProperty("vendorId")
	public Long vendorId() {
		return vendor != null ? vendor.getVendorId() : null;
	}

	@JsonProperty("linkedIn")
	public String getLinkedIn() {
		return vendor != null ? vendor.getLinkedIn() : null;
	}

	@JsonProperty("vendorName")
	public String getOwnerName() {
		return vendor != null ? vendor.getOwnerName() : null;
	}

	@JsonProperty("professionalTitle")
	public String getProfessionalTittle() {
		return vendor != null ? vendor.getProfessionalTittle() : null;
	}

	@JsonProperty("company")
	public String getCompany() {
		return vendor != null ? vendor.getCompany() : null;
	}

	@JsonProperty("bio")
	public String getBio() {
		return vendor != null ? vendor.getBio() : null;
	}

	@JsonProperty("vendorDescription")
	public String getSpeakerDescription() {
		return vendor != null ? vendor.getDescription() : null;
	}

	@JsonProperty("speakerExperience")
	public String getSpeakerExperience() {
		return vendor != null ? vendor.getSpeakerExperience() : null;
	}

	@JsonProperty("areas")
	public SpeakerAreas getAreas() {
		return vendor != null ? vendor.getAreas() : null;
	}

	@JsonProperty("format")
	public SpeakerFormat getFormat() {
		return vendor != null ? vendor.getFormat() : null;
	}

	@JsonProperty("vendorImage")
	public byte[] getVendorImage() {
		return vendor != null ? vendor.getProfileImage() : null;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

//	public ProgramType getProgramType() {
//		return programType;
//	}
//
//	public void setProgramType(ProgramType programType) {
//		this.programType = programType;
//	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public byte[] getDescriptionImage() {
		return descriptionImage;
	}

	public void setDescriptionImage(byte[] descriptionImage) {
		this.descriptionImage = descriptionImage;
	}

	public byte[] getDescriptionVideo() {
		return descriptionVideo;
	}

	public void setDescriptionVideo(byte[] descriptionVideo) {
		this.descriptionVideo = descriptionVideo;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public byte[] getBrochureFile() {
		return brochureFile;
	}

	public void setBrochureFile(byte[] brochureFile) {
		this.brochureFile = brochureFile;
	}

	public LocalTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}

	public LocalTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalTime endTime) {
		this.endTime = endTime;
	}

	public BigDecimal getGst() {
		return gst;
	}

	public void setGst(BigDecimal gst) {
		this.gst = gst;
	}

	public byte[] getCompanyLogo() {
		return companyLogo;
	}

	public void setCompanyLogo(byte[] companyLogo) {
		this.companyLogo = companyLogo;
	}

	public Vendor getVendor() {
		return vendor;
	}

	public void setVendor(Vendor vendor) {
		this.vendor = vendor;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public VendorCategory getVendorCategory() {
		return vendorCategory;
	}

	public void setVendorCategory(VendorCategory vendorCategory) {
		this.vendorCategory = vendorCategory;
	}

	public List<CourseCurriculum> getCurriculums() {
		return curriculums;
	}

	public void setCurriculums(List<CourseCurriculum> curriculums) {
		this.curriculums = curriculums;
	}

	public List<CourseWhoToAttend> getToAttends() {
		return toAttends;
	}

	public void setToAttends(List<CourseWhoToAttend> toAttends) {
		this.toAttends = toAttends;
	}

	public List<CourseWhyToAttend> getWhyToAttends() {
		return whyToAttends;
	}

	public void setWhyToAttends(List<CourseWhyToAttend> whyToAttends) {
		this.whyToAttends = whyToAttends;
	}

	public List<CourseWhatYouGain> getGains() {
		return gains;
	}

	public void setGains(List<CourseWhatYouGain> gains) {
		this.gains = gains;
	}

	public Set<CourseLanguage> getLanguage() {
		return language;
	}

	public void setLanguage(Set<CourseLanguage> language) {
		this.language = language;
	}

	public CourseRegistrationStatus getRegistrationStatus() {
		return registrationStatus;
	}

	public void setRegistrationStatus(CourseRegistrationStatus registrationStatus) {
		this.registrationStatus = registrationStatus;
	}

	public String getExperience() {
		return experience;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	}

	public String getSkills() {
		return skills;
	}

	public void setSkills(String skills) {
		this.skills = skills;
	}

	public CourseProgram(Long id, String title, String description, byte[] descriptionImage, byte[] descriptionVideo,
			BigDecimal price, String mode, LocalDate startDate, LocalDate endDate, String duration, byte[] companyLogo,
			byte[] brochureFile, String experience, String skills, String location,
			CourseRegistrationStatus registrationStatus, LocalTime startTime, LocalTime endTime,
			Set<CourseLanguage> language, BigDecimal gst, Vendor vendor, VendorCategory vendorCategory,
			List<CourseCurriculum> curriculums, List<CourseWhoToAttend> toAttends, List<CourseWhyToAttend> whyToAttends,
			List<CourseWhatYouGain> gains) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.descriptionImage = descriptionImage;
		this.descriptionVideo = descriptionVideo;
		this.price = price;
		this.mode = mode;
		this.startDate = startDate;
		this.endDate = endDate;
		this.duration = duration;
		this.companyLogo = companyLogo;
		this.brochureFile = brochureFile;
		this.experience = experience;
		this.skills = skills;
		this.location = location;
		this.registrationStatus = registrationStatus;
		this.startTime = startTime;
		this.endTime = endTime;
		this.language = language;
		this.gst = gst;
		this.vendor = vendor;
		this.vendorCategory = vendorCategory;
		this.curriculums = curriculums;
		this.toAttends = toAttends;
		this.whyToAttends = whyToAttends;
		this.gains = gains;
	}

	public CourseProgram() {
		super();
		// TODO Auto-generated constructor stub
	}

}
