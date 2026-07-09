package com.IIA.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class SubCurriculum {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String subTittle;
	private String description;

	@ManyToOne
	@JsonBackReference
	private CourseCurriculum courseCurriculum;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSubTittle() {
		return subTittle;
	}

	public void setSubTittle(String subTittle) {
		this.subTittle = subTittle;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public CourseCurriculum getCourseCurriculum() {
		return courseCurriculum;
	}

	public void setCourseCurriculum(CourseCurriculum courseCurriculum) {
		this.courseCurriculum = courseCurriculum;
	}

	public SubCurriculum(Long id, String subTittle, String description, CourseCurriculum courseCurriculum) {
		super();
		this.id = id;
		this.subTittle = subTittle;
		this.description = description;
		this.courseCurriculum = courseCurriculum;
	}

	public SubCurriculum() {
		super();
		// TODO Auto-generated constructor stub
	}

}
