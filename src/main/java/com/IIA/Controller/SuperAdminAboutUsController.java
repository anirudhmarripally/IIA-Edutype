package com.IIA.Controller;

import java.util.List;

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

import com.IIA.Models.SuperAdminAboutUs;
import com.IIA.Service.SuperAdminAboutUsService;

@RestController
@RequestMapping("/super-admin/about-us")
public class SuperAdminAboutUsController {
	
	@Autowired
	private SuperAdminAboutUsService aboutUsService;
	
	@PostMapping("/add/{adminId}")
	public ResponseEntity<?> addAboutUs(@PathVariable Long adminId, @RequestBody SuperAdminAboutUs aboutUs) {
		// Logic to add about us information
		SuperAdminAboutUs savedAboutUs = aboutUsService.addAboutUs(adminId, aboutUs);
		return new ResponseEntity<>(savedAboutUs, HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getAboutUs(@PathVariable Long id) {
		SuperAdminAboutUs aboutUs = aboutUsService.getAboutUs(id);
		return ResponseEntity.ok(aboutUs);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllAboutUs(){
		List<SuperAdminAboutUs> aboutUs = aboutUsService.getAllAboutUs();
		return ResponseEntity.ok(aboutUs);
	}
	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editAboutUs(@PathVariable Long id, @RequestBody SuperAdminAboutUs aboutUs) {
		SuperAdminAboutUs us = aboutUsService.editAboutUs(id,aboutUs);
		return new ResponseEntity<>(us,HttpStatus.OK);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteAboutUs(@PathVariable Long id) {
		aboutUsService.deleteAboutUs(id);
		return ResponseEntity.ok("aboutUs deleted");
	}
     
}
