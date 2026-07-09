package com.IIA.Models;

import com.IIA.Helper.EnumCollections.SpeakerAreas;
import com.IIA.Helper.EnumCollections.SpeakerFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "speaker")
public class Speaker {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;
	private String email;
	private String phoneNumber;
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

	public Speaker(Long id, String name, String email, String phoneNumber, String linkedIn, String professionalTittle,
			String company, String bio, SpeakerAreas areas, String description, SpeakerFormat format,
			String speakerExperience, String comments, byte[] resume) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phoneNumber = phoneNumber;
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
	}

	public Speaker() {
		super();
		// TODO Auto-generated constructor stub
	}

}
