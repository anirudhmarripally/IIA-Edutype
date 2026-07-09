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

import com.IIA.Models.Speaker;
import com.IIA.Service.SpeakerService;

@RestController
@RequestMapping("/speaker")
public class SpeakerController {

	@Autowired
	private SpeakerService speakerService;
	
	@PostMapping("/add")
	public ResponseEntity<?> addSpeaker(@RequestBody Speaker speaker) {
		Speaker add = speakerService.addSpeaker(speaker);
		return new ResponseEntity<>(add,HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getSpeaker(@PathVariable Long id) {
		Speaker get = speakerService.getSpeaker(id);
		return ResponseEntity.ok(get);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllSpeakers() {
		List<Speaker> speakers = speakerService.getAllSpeakers();
		return ResponseEntity.ok(speakers);
	}
	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editSpeaker(@PathVariable Long id,@RequestBody Speaker speaker) {
		Speaker edit = speakerService.editSpeaker(id,speaker);
		return new ResponseEntity<>(edit,HttpStatus.ACCEPTED);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteSpeaker(@PathVariable Long id) {
		speakerService.deleteSpeaker(id);
		return ResponseEntity.ok("speaker deleted");
	}
}
