package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.CourseCurriculum;

public interface CourseCurriculumRepository extends JpaRepository<CourseCurriculum, Long>{

	List<CourseCurriculum> findByCourseProgramId(Long courseId);

}
