package com.IIA.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.SuperAdminProfile;

public interface SuperAdminProfileRepository extends JpaRepository<SuperAdminProfile, Long>{

	boolean existsBy();

}
