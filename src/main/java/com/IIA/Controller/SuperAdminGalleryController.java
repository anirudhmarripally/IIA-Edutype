package com.IIA.Controller;

import java.util.List;
import com.IIA.UtilSecurity.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Models.SuperAdminGallery;
import com.IIA.Service.SuperAdminGalleryService;

@RestController
@RequestMapping("/gallery")
public class SuperAdminGalleryController {


	@Autowired
	private SuperAdminGalleryService galleryService;

    
	
	@PostMapping("/add/{adminId}")
	public ResponseEntity<?> addGallery(@PathVariable Long adminId, @RequestBody SuperAdminGallery gallery) {
		SuperAdminGallery adminGallery = galleryService.addGallery(adminId, gallery);
		return new ResponseEntity<>(adminGallery , HttpStatus.CREATED);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllImages() {
		List<SuperAdminGallery> galleries = galleryService.getAllImages();
		return ResponseEntity.ok(galleries);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getImage(@PathVariable Long id){
		SuperAdminGallery gallery = galleryService.getImage(id);
		return ResponseEntity.ok(gallery);
	}
	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editImage(@PathVariable Long id, @RequestBody SuperAdminGallery gallery) {
		SuperAdminGallery adminGallery = galleryService.editImage(id,gallery);
		return new ResponseEntity<>(adminGallery,HttpStatus.OK);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteImage(@PathVariable Long id) {
		galleryService.deleteImage(id);
		return ResponseEntity.ok("image deleted");
	}
}
