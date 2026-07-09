package com.IIA.Controller;

import java.util.List;
import java.util.Optional;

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

import com.IIA.Models.VendorTeam;
import com.IIA.Service.VendorTeamService;
@CrossOrigin
@RestController
@RequestMapping("/team")
public class VendorTeamController {
	
	@Autowired
	private VendorTeamService vendorTeamService;
	
	@PostMapping("/addteam/{vendorId}")
	public ResponseEntity<VendorTeam> teamAdd(@PathVariable Long vendorId,@RequestBody VendorTeam teamEntity){
		VendorTeam entity = vendorTeamService.teamAdd(vendorId,teamEntity);
		return new ResponseEntity<>(entity,HttpStatus.CREATED);
	}

//	@PostMapping("/add/{userId}")
//	public ResponseEntity<?> addTeam(@RequestBody VendorTeam adminTeam, @PathVariable Long userId) {
//		VendorTeam entity = this.vendorTeamService.addTeam(adminTeam, userId);
//		return new ResponseEntity<>(entity, HttpStatus.OK);
//
//	}

	@GetMapping("/getall/{vendorId}")
	public ResponseEntity<?> getAll(@PathVariable Long vendorId) {
		List<VendorTeam> list = this.vendorTeamService.getAllByVendorId(vendorId);
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	@PutMapping("/editbyid/{teamId}")
	public ResponseEntity<?> editById(@RequestBody VendorTeam VendorTeam, @PathVariable Long teamId) {
		VendorTeam dto = this.vendorTeamService.editAdmin(VendorTeam, teamId);
		return new ResponseEntity<>(dto, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{teamId}")
	public ResponseEntity<?> deleteById(@PathVariable Long teamId) {
		this.vendorTeamService.deleteById(teamId);
		return new ResponseEntity<>("deleted Successfully", HttpStatus.OK);
	}

	@GetMapping("/getbyid/{teamId}")
	public ResponseEntity<?> getById(@PathVariable Long teamId) {
		Optional<VendorTeam> opt = this.vendorTeamService.getById(teamId);
		return new ResponseEntity<>(opt, HttpStatus.OK);
	}
}
