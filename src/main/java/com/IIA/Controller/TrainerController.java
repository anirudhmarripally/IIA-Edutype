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

import com.IIA.Models.Trainer;
import com.IIA.Service.TrainerService;

@RestController
@RequestMapping("/trainer")
public class TrainerController {

	@Autowired
	private TrainerService trainerService;
	
	@PostMapping("/add")
	public ResponseEntity<?> addTrainer(@RequestBody Trainer trainer) {
		Trainer add = trainerService.addTrainer(trainer);
		return new ResponseEntity<>(add,HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getTrainer(@PathVariable Long id) {
		Trainer get = trainerService.getTrainer(id);
		return ResponseEntity.ok(get);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllTrainers() {
		List<Trainer> trainers = trainerService.getAllTrainers();
		return ResponseEntity.ok(trainers);
	}
	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editTrainer(@PathVariable Long id,@RequestBody Trainer Trainer) {
		Trainer edit = trainerService.editTrainer(id,Trainer);
		return new ResponseEntity<>(edit,HttpStatus.ACCEPTED);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteTrainer(@PathVariable Long id) {
		trainerService.deleteTrainer(id);
		return ResponseEntity.ok("Trainer deleted");
	}
}
