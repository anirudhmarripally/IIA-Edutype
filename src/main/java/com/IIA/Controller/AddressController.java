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

import com.IIA.Models.Address;
import com.IIA.Service.AddressService;

@RestController
@RequestMapping("/address")
public class AddressController {

	@Autowired
	private AddressService addressService;

	@PostMapping("/add/{userId}")
	public ResponseEntity<?> addAddress(@PathVariable Long userId, @RequestBody Address address) {
		Address add = addressService.addAddress(userId, address);
		return new ResponseEntity<>(add, HttpStatus.CREATED);
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getAddress(@PathVariable Long id) {
		Address get = addressService.getAddress(id);
		return ResponseEntity.ok(get);
	}

	@GetMapping("/user/{userId}")
	public ResponseEntity<?> getAddressesByUser(@PathVariable Long userId) {
		List<Address> addresses = addressService.getAddressesByUser(userId);
		return ResponseEntity.ok(addresses);
	}

	@GetMapping("/all")
	public ResponseEntity<?> getAllAdress() {
		List<Address> addresses = addressService.getAllAdress();
		return ResponseEntity.ok(addresses);
	}

	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editAddress(@PathVariable Long id, @RequestBody Address address) {
		Address edit = addressService.editAddress(id, address);
		return new ResponseEntity<>(edit, HttpStatus.ACCEPTED);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteAddress(@PathVariable Long id) {
		addressService.deleteAddress(id);
		return ResponseEntity.noContent().build();
	}

}
