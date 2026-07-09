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

import com.IIA.Models.SuperAdminProfile;
import com.IIA.Service.SuperAdminProfileService;

@RestController
@RequestMapping("/super-admin-profile")
public class SuperAdminProfileController {

	@Autowired
	private SuperAdminProfileService profileService;
	
	@PostMapping("/add/{id}")
	public ResponseEntity<?> addProfile(@PathVariable Long id, @RequestBody SuperAdminProfile adminProfile) {
		SuperAdminProfile superAdminProfile = profileService.addProfile(id,adminProfile);
		return new ResponseEntity<>(superAdminProfile, HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getProfileById(@PathVariable Long id) {
		SuperAdminProfile adminProfile = profileService.getProfileById(id);
		return ResponseEntity.ok(adminProfile);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllProfiles() {
		List<SuperAdminProfile> adminProfiles = profileService.getAllProfiles();
		return ResponseEntity.ok(adminProfiles);
	}
	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editProfileById(@PathVariable Long id, @RequestBody SuperAdminProfile adminProfile) {
		SuperAdminProfile profile = profileService.editProfileById(id,adminProfile);
		return new ResponseEntity<>(profile,HttpStatus.ACCEPTED);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteProfile(@PathVariable Long id){
		profileService.deleteProfile(id);
		return ResponseEntity.noContent().build();
	}
}
