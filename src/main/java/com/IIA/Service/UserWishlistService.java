package com.IIA.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.CourseProgram;
import com.IIA.Models.User;
import com.IIA.Models.UserWishlist;
import com.IIA.Repositories.CourseProgramRepository;
import com.IIA.Repositories.UserRepository;
import com.IIA.Repositories.UserWishlistRepository;

import jakarta.transaction.Transactional;

@Service
public class UserWishlistService {
	
	@Autowired
	private UserWishlistRepository wishlistRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private CourseProgramRepository programRepository;

	@Transactional
	public UserWishlist addToWishlist(Long userId, Long courseId, String courseTitle) {
	    if (wishlistRepository.existsByUserIdAndCourseId(userId, courseId)) {
	        throw new RuntimeException("Already in wishlist");
	    }

	    User user = userRepository.findById(userId)
	        .orElseThrow(() -> new ResourceNotFoundException("User not found"));
	    CourseProgram courseProgram = programRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("course not found"));

	    UserWishlist entry = new UserWishlist();
	    entry.setUser(user);
	    entry.setCourseId(courseProgram.getId());
	    entry.setCourseTitle(courseTitle);
	    entry.setAddedAt(LocalDateTime.now());
	    entry.setImage(courseProgram.getDescriptionImage());

	   return wishlistRepository.save(entry);
	}

	public UserWishlist getWishlistById(Long id) {
		return wishlistRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("wishlist not found"));
	}

	public List<UserWishlist> getWishlistByUser(Long userId) {
		return wishlistRepository.findByUserId(userId);
	}

	public void removeCourse(Long id) {
		UserWishlist wishlist = wishlistRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("wishlist not found"));
		
		wishlistRepository.delete(wishlist);
		
	}


}
