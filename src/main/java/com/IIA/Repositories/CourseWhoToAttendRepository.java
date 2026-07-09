package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.CourseWhoToAttend;

public interface CourseWhoToAttendRepository extends JpaRepository<CourseWhoToAttend, Long>{

	List<CourseWhoToAttend> findByCourseProgramId(Long courseId);

}
