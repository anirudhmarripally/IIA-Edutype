package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.WalkInDriveOpt;

public interface WalkInDriveOptRepository extends JpaRepository<WalkInDriveOpt, Long>{

	List<WalkInDriveOpt> findByVendorId(Long vendorId);

}
