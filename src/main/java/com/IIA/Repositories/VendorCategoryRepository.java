package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.VendorCategory;

public interface VendorCategoryRepository extends JpaRepository<VendorCategory, Long>{

	List<VendorCategory> findByVendorId(Long vendorId);

}
