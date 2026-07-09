package com.IIA.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.AdminUser;

public interface AdminUserRepository extends JpaRepository<AdminUser, Long>{

	Optional<AdminUser> findByUsername(String username);

	boolean existsByUsername(String username);

}
