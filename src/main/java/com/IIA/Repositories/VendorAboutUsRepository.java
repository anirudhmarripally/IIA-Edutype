package com.IIA.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.VendorAboutUs;

public interface VendorAboutUsRepository extends JpaRepository<VendorAboutUs, Long>{

	VendorAboutUs findByVendorVendorId(Long vendorId);

}
