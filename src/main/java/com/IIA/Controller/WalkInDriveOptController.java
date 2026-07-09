package com.IIA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Models.WalkInDriveOpt;
import com.IIA.Service.WalkInDriveOptService;

@RestController
@RequestMapping("/walk-in")
public class WalkInDriveOptController {

	@Autowired
	private WalkInDriveOptService optService;
	
	@PostMapping("/opt/{courseId}/user/{userId}")
	public ResponseEntity<WalkInDriveOpt> optWalk(@PathVariable Long courseId,@PathVariable Long userId,@RequestBody WalkInDriveOpt opt) {
		return new ResponseEntity<>(optService.optWalk(courseId,userId,opt),HttpStatus.ACCEPTED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getOpted(@PathVariable Long id) {
		WalkInDriveOpt opt = optService.getOpted(id);
		return ResponseEntity.ok(opt);
	}
	@GetMapping("/vendor/{vendorId}")
	public ResponseEntity<?> getOptVendor(@PathVariable Long vendorId) {
		List<WalkInDriveOpt> opt = optService.getOptVendor(vendorId);
		return ResponseEntity.ok(opt);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllOpted() {
		List<WalkInDriveOpt> opt = optService.getAllOpted();
		return ResponseEntity.ok(opt);
	}
}
