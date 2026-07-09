package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.CourseCategory;

public interface CourseCategoryRepository extends JpaRepository<CourseCategory, Long>{

	List<CourseCategory> findByAdminId(Long adminId);

}
