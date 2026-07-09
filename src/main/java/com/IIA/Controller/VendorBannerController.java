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

import com.IIA.Models.VendorBanner;
import com.IIA.Service.VendorBannerService;
@CrossOrigin
@RestController
@RequestMapping("/banner")
public class VendorBannerController {

	@Autowired
	private VendorBannerService vendorBannerService;
	
	@PostMapping("/add/{vendorId}")
	public ResponseEntity<?> addBanner(@PathVariable Long vendorId, @RequestBody VendorBanner vendorBanner) {
		VendorBanner banner = vendorBannerService.addBanner(vendorId,vendorBanner);
		return new ResponseEntity<>(banner, HttpStatus.CREATED);
	}
	@GetMapping("/vendor/{vendorId}")
	public ResponseEntity<?> getBannerByVendor(@PathVariable Long vendorId) {
		VendorBanner banner = vendorBannerService.getBannerByVendor(vendorId);
		return ResponseEntity.ok(banner);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getBannerById(@PathVariable Long id) {
		VendorBanner banner = vendorBannerService.getBannerById(id);
		return ResponseEntity.ok(banner);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllBanners(){
		List<VendorBanner> banners = vendorBannerService.getAllBanners();
		return ResponseEntity.ok(banners);
	}
	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editBannerById(@PathVariable Long id, @RequestBody VendorBanner banner) {
		VendorBanner vendorBanner = vendorBannerService.editBannerById(id,banner);
		return new ResponseEntity<>(vendorBanner,HttpStatus.ACCEPTED);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteBanner(@PathVariable Long id) {
		vendorBannerService.deleteBanner(id);
		return ResponseEntity.ok().build();
	}
}
