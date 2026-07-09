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

import com.IIA.Models.Vendor;
import com.IIA.Service.VendorService;
@CrossOrigin
@RestController
@RequestMapping("/vendor")
public class VendorController {

	@Autowired
	VendorService vendorService;
	
	@PostMapping("/create/{vendorId}")
	public ResponseEntity<?> addVendor(@PathVariable Long vendorId, @RequestBody Vendor vendor){
		Vendor add = vendorService.addVendor(vendorId,vendor);
		return new ResponseEntity<>(add,HttpStatus.CREATED);
	}
	@GetMapping("/{vendorId}")
	public ResponseEntity<?> getVendorById(@PathVariable Long vendorId){
		Vendor vendor = vendorService.getVendorById(vendorId);
		return ResponseEntity.ok(vendor);
	}
	@GetMapping("/getall")
	public ResponseEntity<?> getAllVendors(){
		List<Vendor> vendor = vendorService.getAllVendors();
		return ResponseEntity.ok(vendor);
	}
	@PutMapping("/edit/{vendorId}")
	public ResponseEntity<?> editVendorById(@PathVariable Long vendorId, @RequestBody Vendor updatedVendor){
		Vendor vend = vendorService.editVendorById(vendorId,updatedVendor);
		return ResponseEntity.ok(vend);
	}
	@DeleteMapping("/delete/{vendorId}")
	public ResponseEntity<?> deleteVendorById(@PathVariable Long vendorId){
		vendorService.deleteVendorById(vendorId);
		return new ResponseEntity<>("vendor deleted successfully with id: "+vendorId,HttpStatus.OK);
	}

}
