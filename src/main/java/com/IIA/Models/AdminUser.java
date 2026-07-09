package com.IIA.Models;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.IIA.Helper.EnumCollections.BusinessModule;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "admin_user")
public class AdminUser implements UserDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@Column(unique = true)
	private String email;

	private String phoneNumber;
	private String username;
	private String password;

	private Long parentId; // null = SuperDuperAdmin, not null = SuperAdmin

	@OneToOne
	@JsonIgnore
	private SuperAdminProfile profile;

	@OneToOne
	@JsonIgnore
	private SuperAdminBanner banner;

	@OneToOne
	@JsonIgnore
	private SuperAdminAboutUs superAdminAboutUs;

	@OneToMany
	@JsonIgnore
	private List<SuperAdminGallery> adminGalleries;
	
	@OneToMany
	@JsonIgnore
	private List<SuperAdminTeam> adminTeams;

	private boolean enabled;

	@ElementCollection(fetch = FetchType.EAGER)
	@Enumerated(EnumType.STRING)
	@CollectionTable(name = "super_business_modules", joinColumns = @JoinColumn(name = "id"))
	@Column(name = "module")
	private Set<BusinessModule> businessModules = new HashSet<>();

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		String role = (parentId == null) ? "ROLE_SUPER_DUPER_ADMIN" : "ROLE_SUPER_ADMIN";
		return List.of(new SimpleGrantedAuthority(role));
	}

	@Override
	public String getUsername() {
		return username;
	}

	@Override
	public String getPassword() {
		return password;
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

	@Override
	public boolean isEnabled() {
		return enabled;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public Long getParentId() {
		return parentId;
	}

	public void setParentId(Long parentId) {
		this.parentId = parentId;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public SuperAdminProfile getProfile() {
		return profile;
	}

	public void setProfile(SuperAdminProfile profile) {
		this.profile = profile;
	}

	public SuperAdminBanner getBanner() {
		return banner;
	}

	public void setBanner(SuperAdminBanner banner) {
		this.banner = banner;
	}

	public Set<BusinessModule> getBusinessModules() {
		return businessModules;
	}

	public void setBusinessModules(Set<BusinessModule> businessModules) {
		this.businessModules = businessModules;
	}

	public List<SuperAdminGallery> getAdminGalleries() {
		return adminGalleries;
	}

	public void setAdminGalleries(List<SuperAdminGallery> adminGalleries) {
		this.adminGalleries = adminGalleries;
	}


	public List<SuperAdminTeam> getAdminTeams() {
		return adminTeams;
	}

	public void setAdminTeams(List<SuperAdminTeam> adminTeams) {
		this.adminTeams = adminTeams;
	}

	public SuperAdminAboutUs getSuperAdminAboutUs() {
		return superAdminAboutUs;
	}

	public void setSuperAdminAboutUs(SuperAdminAboutUs superAdminAboutUs) {
		this.superAdminAboutUs = superAdminAboutUs;
	}

	public AdminUser(Long id, String name, String email, String phoneNumber, String username, String password,
			Long parentId, SuperAdminProfile profile, SuperAdminBanner banner, SuperAdminAboutUs superAdminAboutUs,
			List<SuperAdminGallery> adminGalleries, List<SuperAdminTeam> adminTeams, boolean enabled,
			Set<BusinessModule> businessModules) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.username = username;
		this.password = password;
		this.parentId = parentId;
		this.profile = profile;
		this.banner = banner;
		this.superAdminAboutUs = superAdminAboutUs;
		this.adminGalleries = adminGalleries;
		this.adminTeams = adminTeams;
		this.enabled = enabled;
		this.businessModules = businessModules;
	}

	public AdminUser() {
		super();
		// TODO Auto-generated constructor stub
	}

}