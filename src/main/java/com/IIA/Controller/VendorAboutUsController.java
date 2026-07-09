package com.IIA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Models.VendorAboutUs;

import com.IIA.Service.VendorAboutUsService;
@CrossOrigin
@RestController
@RequestMapping("/aboutus")
public class VendorAboutUsController {

	@Autowired
	private VendorAboutUsService vendorAboutUsService;

	@PostMapping("/add/{vendorId}")
	public ResponseEntity<?> addAboutUs(@PathVariable Long vendorId, @RequestBody VendorAboutUs vendorAboutUs) {
		VendorAboutUs aboutUs = vendorAboutUsService.addAboutUs(vendorId, vendorAboutUs);
		return new ResponseEntity<>(aboutUs, HttpStatus.CREATED);
	}

	@GetMapping("/vendor/{vendorId}")
	public ResponseEntity<?> getAboutUsByVendor(@PathVariable Long vendorId) {
		VendorAboutUs aboutUs = vendorAboutUsService.getAboutUsByVendor(vendorId);
		return ResponseEntity.ok(aboutUs);
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getAboutUsById(@PathVariable Long id) {
		VendorAboutUs aboutUs = vendorAboutUsService.getAboutUsById(id);
		return ResponseEntity.ok(aboutUs);
	}

	@GetMapping("/all")
	public ResponseEntity<?> getAllAboutUs() {
		List<VendorAboutUs> aboutUs = vendorAboutUsService.getAllAboutUs();
		return ResponseEntity.ok(aboutUs);
	}

	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editAboutUsById(@PathVariable Long id, @RequestBody VendorAboutUs aboutUs) {
		VendorAboutUs vendorAboutUs = vendorAboutUsService.editAboutUsById(id, aboutUs);
		return new ResponseEntity<>(vendorAboutUs, HttpStatus.ACCEPTED);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteAboutUs(@PathVariable Long id) {
		vendorAboutUsService.deleteAboutUs(id);
		return ResponseEntity.ok().build();
	}
}
