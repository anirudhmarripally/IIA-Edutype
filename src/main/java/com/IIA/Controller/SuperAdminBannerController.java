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

import com.IIA.Models.SuperAdminBanner;
import com.IIA.Service.SuperAdminBannerService;

@RestController
@RequestMapping("/admin-banner")
public class SuperAdminBannerController {

	@Autowired
	private SuperAdminBannerService bannerService;
	
	@PostMapping("/add/{id}")
	public ResponseEntity<?> addBanner(@PathVariable Long id, @RequestBody SuperAdminBanner banner) {
		SuperAdminBanner adminBanner = bannerService.addBanner(id,banner);
		return new ResponseEntity<>(adminBanner,HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getBanner(@PathVariable Long id) {
		SuperAdminBanner adminBanner = bannerService.getBanner(id);
		return ResponseEntity.ok(adminBanner);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllBanner() {
		List<SuperAdminBanner> adminBanners = bannerService.getAllbanner();
		return ResponseEntity.ok(adminBanners);
	}
	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editBanner(@PathVariable Long id, @RequestBody SuperAdminBanner banner) {
		SuperAdminBanner adminBanner = bannerService.editBanner(id,banner);
		return new ResponseEntity<>(adminBanner,HttpStatus.ACCEPTED);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteBanner(@PathVariable Long id){
		bannerService.deleteBanner(id);
		return ResponseEntity.noContent().build();
	}
}
