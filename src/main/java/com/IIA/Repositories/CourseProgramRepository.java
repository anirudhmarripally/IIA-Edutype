package com.IIA.Repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.IIA.Models.CourseProgram;

public interface CourseProgramRepository extends JpaRepository<CourseProgram, Long>{

//	@EntityGraph(attributePaths = {
//			   "extraFields",
//			   "curriculum",
//			   "url",
//			   "team",
//			   "courseTestimonials"
//			})
//			@Query("SELECT cp FROM CourseProgram cp")
//	List<CourseProgram> findByVendor_VendorId(Long vendorId);
	
//	@Query("SELECT DISTINCT cp FROM CourseProgram cp")
	List<CourseProgram> findAllByVendor_VendorId(Long vendorId);

	List<CourseProgram> findByVendorCategoryId(Long categoryId);
	
//	 @EntityGraph(attributePaths = {
//		        "extraFields",
//		        "curriculum",
//		        "url",
//		        "team",
//		        "courseTestimonials"
//		    })
//		    List<CourseProgram> findAll();
//
//		    @EntityGraph(attributePaths = {
//		        "extraFields",
//		        "curriculum",
//		        "url",
//		        "team",
//		        "courseTestimonials"
//		    })
//		    Optional<CourseProgram> findById(Long id);

//	@Query("SELECT DISTINCT cp FROM CourseProgram cp")
//	List<CourseProgram> findAllBasic();
	




}
