package com.IIA.Models;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class CourseCurriculum {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String tittle;

	@OneToMany(mappedBy = "courseCurriculum", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference
	private List<SubCurriculum> subCurriculum = new ArrayList<>();


	@ManyToOne
//	@JsonBackReference
	@JsonIgnore
	private CourseProgram courseProgram;
	
	@JsonProperty("courseId")
	private Long getCourseId() {
		return courseProgram !=null	? courseProgram.getId() : 0;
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

	public List<SubCurriculum> getSubCurriculum() {
		return subCurriculum;
	}

	public void setSubCurriculum(List<SubCurriculum> subCurriculum) {
		this.subCurriculum = subCurriculum;
	}

	public CourseProgram getCourseProgram() {
		return courseProgram;
	}

	public void setCourseProgram(CourseProgram courseProgram) {
		this.courseProgram = courseProgram;
	}

	public CourseCurriculum(Long id, String tittle, List<SubCurriculum> subCurriculum, CourseProgram courseProgram) {
		super();
		this.id = id;
		this.tittle = tittle;
		this.subCurriculum = subCurriculum;
		this.courseProgram = courseProgram;
	}

	public CourseCurriculum() {
		super();
		// TODO Auto-generated constructor stub
	}

}
