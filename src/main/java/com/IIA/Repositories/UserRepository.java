package com.IIA.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.User;

public interface UserRepository extends JpaRepository<User, Long>{

	Optional<User> findByEmail(String email);
    Optional<User> findByResetToken(String token);

}
