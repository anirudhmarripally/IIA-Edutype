package com.IIA.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.CourseRegister;
import com.IIA.Models.CourseRegisterItem;

public interface CourseRegisterItemrepository extends JpaRepository<CourseRegisterItem, Long>{

//	Optional<CourseRegister> findByCourseIdAndCourseRegister_UserId(Long id, Long userId);
	Optional<CourseRegisterItem> findByCourseIdAndCourseRegister_UserId(Long courseId, Long userId);

	boolean existsByCourseIdAndCourseRegister_UserId(Long courseId, Long userId);


}
