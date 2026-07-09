package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.CourseFeedback;

public interface CourseFeedbackRepository extends JpaRepository<CourseFeedback, Long>{

	boolean existsByCourseIdAndUserId(Long courseId, Long userId);

	List<CourseFeedback> findByCourseId(Long courseId);

	List<CourseFeedback> findByUserId(Long userId);

}
