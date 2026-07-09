package com.IIA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Models.UserWishlist;
import com.IIA.Service.UserWishlistService;

@RestController
@RequestMapping("/wishlist")
public class UserWishlistController {

	@Autowired
	private UserWishlistService wishlistService;
	
	@PostMapping("/{courseId}")
    public ResponseEntity<?> add(@PathVariable Long courseId, @RequestParam Long userId, @RequestParam String courseTitle) {
		UserWishlist wishlist =  wishlistService.addToWishlist(userId, courseId, courseTitle);
        return new ResponseEntity<>(wishlist,HttpStatus.CREATED);
    }
	@GetMapping("/{id}")
	public ResponseEntity<?> getWishlistById(@PathVariable Long id) {
		UserWishlist wishlist = wishlistService.getWishlistById(id);
		return ResponseEntity.ok(wishlist);
	}
	@GetMapping("/user/{userId}")
	public ResponseEntity<?> getWishlistByUser(@PathVariable Long userId) {
		List<UserWishlist> wishlists = wishlistService.getWishlistByUser(userId);
		return ResponseEntity.ok(wishlists);
 	}
	@DeleteMapping("/remove/{id}")
	public ResponseEntity<?> removeCourse(@PathVariable Long id) {
		wishlistService.removeCourse(id);
		return ResponseEntity.ok("course removed successfully");
	}
	
}
