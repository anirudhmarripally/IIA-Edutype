package com.IIA.Models;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class CourseFeedback {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long courseId;
	private Long userId;

	private int rating; // 1 to 5 stars
	private String comment;

	private LocalDateTime createdAt = LocalDateTime.now();

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "course_register_item_id")
	@JsonBackReference
	private CourseRegisterItem courseRegisterItem;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public CourseRegisterItem getCourseRegisterItem() {
		return courseRegisterItem;
	}

	public void setCourseRegisterItem(CourseRegisterItem courseRegisterItem) {
		this.courseRegisterItem = courseRegisterItem;
	}

	public CourseFeedback(Long id, Long courseId, Long userId, int rating, String comment, LocalDateTime createdAt,
			CourseRegisterItem courseRegisterItem) {
		super();
		this.id = id;
		this.courseId = courseId;
		this.userId = userId;
		this.rating = rating;
		this.comment = comment;
		this.createdAt = createdAt;
		this.courseRegisterItem = courseRegisterItem;
	}

	public CourseFeedback() {
		super();
		// TODO Auto-generated constructor stub
	}

}
