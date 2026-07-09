package com.IIA.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.VendorBanner;

public interface VendorBannerRepository extends JpaRepository<VendorBanner, Long>{

	VendorBanner findByVendorVendorId(Long vendorId);

}
