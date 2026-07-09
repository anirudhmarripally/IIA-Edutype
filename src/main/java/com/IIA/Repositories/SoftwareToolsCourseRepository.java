package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.SoftwareToolsCourse;

public interface SoftwareToolsCourseRepository extends JpaRepository<SoftwareToolsCourse, Long>{

	List<SoftwareToolsCourse> findByCourseProgramId(Long courseId);

}
