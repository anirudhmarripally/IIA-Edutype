package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.CourseEnquiry;

public interface CourseEnquiryRepository extends JpaRepository<CourseEnquiry, Long>{
	
	List<CourseEnquiry> findByVendorVendorId(Long vendorId);
    List<CourseEnquiry> findByUserId(Long userId);
}
