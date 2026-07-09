package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.VendorTeam;

public interface VendorTeamRepository extends JpaRepository<VendorTeam, Long>{

	List<VendorTeam> findByVendorId(Long vendorId);

}
