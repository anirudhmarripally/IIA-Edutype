package com.IIA.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Models.SuperAdminBilling;
import com.IIA.Service.SuperAdminBillingService;

@RestController
@RequestMapping("/admin-billing")
public class SuperAdminBillingController {

	@Autowired
	private SuperAdminBillingService billingService;
	
	@PostMapping("/add")
	public ResponseEntity<?> addBilling(@RequestBody SuperAdminBilling billing) {
		SuperAdminBilling adminBilling = billingService.addBilling(billing);
		return new ResponseEntity<>(adminBilling,HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getBilling(@PathVariable Long id) {
		SuperAdminBilling billing = billingService.getBilling(id);
		return ResponseEntity.ok(billing);
	}
	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editBilling(@PathVariable Long id, @RequestBody SuperAdminBilling billing) {
		SuperAdminBilling adminBilling = billingService.editBilling(id,billing);
		return new ResponseEntity<>(adminBilling,HttpStatus.ACCEPTED);
	}
}
