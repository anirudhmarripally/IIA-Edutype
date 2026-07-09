package com.IIA.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class CourseWhyToAttend {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String tittle;
	private String description;

	@ManyToOne
	@JsonIgnore
	private CourseProgram courseProgram;
	
	@JsonProperty("courseId")
	public Long getCourseId() {
		return courseProgram !=null ? courseProgram.getId() : 0;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTittle() {
		return tittle;
	}

	public void setTittle(String tittle) {
		this.tittle = tittle;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public CourseProgram getCourseProgram() {
		return courseProgram;
	}

	public void setCourseProgram(CourseProgram courseProgram) {
		this.courseProgram = courseProgram;
	}

	public CourseWhyToAttend(Long id, String tittle, String description, CourseProgram courseProgram) {
		super();
		this.id = id;
		this.tittle = tittle;
		this.description = description;
		this.courseProgram = courseProgram;
	}

	public CourseWhyToAttend() {
		super();
		// TODO Auto-generated constructor stub
	}

}
