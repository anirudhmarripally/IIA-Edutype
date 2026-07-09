package com.IIA.Models;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "vendor_team")
public class VendorTeam {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long teamId;

	private Long vendorId;

	private String name;
	private String designation;
	private String description;
	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] image;

	public Long getTeamId() {
		return teamId;
	}

	public void setTeamId(Long teamId) {
		this.teamId = teamId;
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

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public byte[] getImage() {
		return image;
	}

	public void setImage(byte[] image) {
		this.image = image;
	}

	public VendorTeam(Long teamId, Long vendorId, String name, String designation, String description, byte[] image) {
		super();
		this.teamId = teamId;
		this.vendorId = vendorId;
		this.name = name;
		this.designation = designation;
		this.description = description;
		this.image = image;
	}

	public VendorTeam() {
		super();
		// TODO Auto-generated constructor stub
	}

}
