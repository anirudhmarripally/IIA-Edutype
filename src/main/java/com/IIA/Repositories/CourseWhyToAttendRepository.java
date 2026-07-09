package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.CourseWhyToAttend;

public interface CourseWhyToAttendRepository extends JpaRepository<CourseWhyToAttend, Long>{

	List<CourseWhyToAttend> findByCourseProgramId(Long courseId);

}
