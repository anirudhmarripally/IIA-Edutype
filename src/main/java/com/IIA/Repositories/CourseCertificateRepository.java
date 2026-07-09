package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.CourseCertificate;

public interface CourseCertificateRepository extends JpaRepository<CourseCertificate, Long>{

	List<CourseCertificate> findByUserId(Long userId);

	List<CourseCertificate> findByVendorId(Long vendorId);

//	List<CourseCertificate> findByCourseRegisterItemId(Long itemId);

}
