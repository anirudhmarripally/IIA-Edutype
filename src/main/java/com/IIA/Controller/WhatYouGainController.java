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

import com.IIA.Models.CourseWhatYouGain;
import com.IIA.Service.WhatYouGainService;

@RestController
@RequestMapping("/gain")
public class WhatYouGainController {

	@Autowired
	private WhatYouGainService gainService;
	
	@PostMapping("/add/{courseId}")
	public ResponseEntity<?> addGainByCourse(@PathVariable Long courseId,@RequestBody CourseWhatYouGain gain) {
		CourseWhatYouGain youGain = gainService.addGainByCourse(courseId, gain);
		return new ResponseEntity<>(youGain, HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getGaining(@PathVariable Long id) {
		CourseWhatYouGain gain = gainService.getGaining(id);
		return ResponseEntity.ok(gain);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllGain() {
		List<CourseWhatYouGain> gains = gainService.getAllGain();
		return ResponseEntity.ok(gains);
	}
	@GetMapping("/course/{courseId}")
	public ResponseEntity<?> getGainByCourse(@PathVariable Long courseId) {
		List<CourseWhatYouGain> gains = gainService.getGainByCourse(courseId);
		return ResponseEntity.ok(gains);
	}
	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editGain(@PathVariable Long id, @RequestBody CourseWhatYouGain gain) {
		CourseWhatYouGain whatYouGain = gainService.editGain(id,gain);
		return new ResponseEntity<>(whatYouGain,HttpStatus.ACCEPTED);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteGain(@PathVariable Long id) {
		gainService.deleteGain(id);
		return ResponseEntity.ok("deleted");
	}
}
