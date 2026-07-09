package com.IIA.Models;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.IIA.Helper.EnumCollections.IndustryType;
import com.IIA.Helper.EnumCollections.SpeakerAreas;
import com.IIA.Helper.EnumCollections.SpeakerFormat;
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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "vendor_enquiry")
public class VendorEnquiry implements UserDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long vendorId;

	private String name;
	@Column(unique = true)
	private String email;
	private String mobileNumber;
	private String city;
	private Long parentId;
	private String companyName;
	private String username;
	private String password;
	private boolean enabled;
	@Enumerated(EnumType.STRING)
	private RoleEnum role; // VENDOR or EMPLOYEE

	public enum RoleEnum {
		VENDOR, EMPLOYEE
	}

	private String linkedIn;
	private String professionalTittle;
	private String company;
	private String bio;
	private SpeakerAreas areas;
	private String description;
	private SpeakerFormat format;
	private String speakerExperience;
	private String comments;
	@Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte[] resume;

	private IndustryType industryType;

	@OneToMany(mappedBy = "vendorEnquiry", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonIgnore
	private List<Payment> payments;

	// UserDetails methods
	@OneToOne(mappedBy = "vendorEnquiry", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonIgnore
	private VendorSubscription vendorSubscription;

	@Override
	@JsonIgnore
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role.name()));
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	public Long getVendorId() {
		return vendorId;
	}

	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
	}

	public List<Payment> getPayments() {
		return payments;
	}

	public void setPayments(List<Payment> payments) {
		this.payments = payments;
	}

	public VendorSubscription getVendorSubscription() {
		return vendorSubscription;
	}

	public void setVendorSubscription(VendorSubscription vendorSubscription) {
		this.vendorSubscription = vendorSubscription;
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

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Long getParentId() {
		return parentId;
	}

	public void setParentId(Long parentId) {
		this.parentId = parentId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public RoleEnum getRole() {
		return role;
	}

	public void setRole(RoleEnum role) {
		this.role = role;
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

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public byte[] getResume() {
		return resume;
	}

	public void setResume(byte[] resume) {
		this.resume = resume;
	}

	public IndustryType getIndustryType() {
		return industryType;
	}

	public void setIndustryType(IndustryType industryType) {
		this.industryType = industryType;
	}

	public VendorEnquiry(Long vendorId, String name, String email, String mobileNumber, String city, Long parentId,
			String companyName, String username, String password, boolean enabled, RoleEnum role, String linkedIn,
			String professionalTittle, String company, String bio, SpeakerAreas areas, String description,
			SpeakerFormat format, String speakerExperience, String comments, byte[] resume, IndustryType industryType,
			List<Payment> payments, VendorSubscription vendorSubscription) {
		super();
		this.vendorId = vendorId;
		this.name = name;
		this.email = email;
		this.mobileNumber = mobileNumber;
		this.city = city;
		this.parentId = parentId;
		this.companyName = companyName;
		this.username = username;
		this.password = password;
		this.enabled = enabled;
		this.role = role;
		this.linkedIn = linkedIn;
		this.professionalTittle = professionalTittle;
		this.company = company;
		this.bio = bio;
		this.areas = areas;
		this.description = description;
		this.format = format;
		this.speakerExperience = speakerExperience;
		this.comments = comments;
		this.resume = resume;
		this.industryType = industryType;
		this.payments = payments;
		this.vendorSubscription = vendorSubscription;
	}

	public VendorEnquiry() {
		super();
		// TODO Auto-generated constructor stub
	}

}
