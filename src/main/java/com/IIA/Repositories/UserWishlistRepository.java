package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.UserWishlist;

public interface UserWishlistRepository extends JpaRepository<UserWishlist, Long>{

	boolean existsByUserIdAndCourseId(Long userId, Long courseId);

	List<UserWishlist> findByUserId(Long userId);

}
