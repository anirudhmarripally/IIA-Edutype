package com.IIA.Repositories;

import java.util.List;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.VendorEnquiry;

public interface VendorEnquiryRepository extends JpaRepository<VendorEnquiry, Long>{

	List<VendorEnquiry> findAllByParentId(Long vendorId);

	VendorEnquiry findByEmail(String emailId);

	boolean existsByEmail(String email);

	boolean existsByUsername(String username);

	Optional<VendorEnquiry> findByUsernameAndPassword(String username, String password);

	void deleteByParentId(Long vendorId);

	Optional<VendorEnquiry> findByUsername(String username);

}
