package com.IIA.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;

@Entity
public class SoftwareToolsCourse {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] skillImage;

	@ManyToOne
	@JsonIgnore
	private CourseProgram courseProgram;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public byte[] getSkillImage() {
		return skillImage;
	}

	public void setSkillImage(byte[] skillImage) {
		this.skillImage = skillImage;
	}

	public CourseProgram getCourseProgram() {
		return courseProgram;
	}

	public void setCourseProgram(CourseProgram courseProgram) {
		this.courseProgram = courseProgram;
	}

	public SoftwareToolsCourse(Long id, byte[] skillImage, CourseProgram courseProgram) {
		super();
		this.id = id;
		this.skillImage = skillImage;
		this.courseProgram = courseProgram;
	}

	public SoftwareToolsCourse() {
		super();
		// TODO Auto-generated constructor stub
	}

}
