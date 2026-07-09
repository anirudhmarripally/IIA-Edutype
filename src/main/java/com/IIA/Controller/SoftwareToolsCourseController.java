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

import com.IIA.Models.SoftwareToolsCourse;
import com.IIA.Service.SoftwareToolsCourseService;

@RestController
@RequestMapping("/software-tools-course")
public class SoftwareToolsCourseController {

	@Autowired
	private SoftwareToolsCourseService courseService;
	
	@PostMapping("/add/{courseId}")
	public ResponseEntity<?> addToolByCourse(@PathVariable Long courseId, @RequestBody SoftwareToolsCourse tool) {
		SoftwareToolsCourse course = courseService.addToolByCourse(courseId,tool);
		return new ResponseEntity<>(course, HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getTool(@PathVariable Long id) {
		 SoftwareToolsCourse course = courseService.getTool(id);
		 return ResponseEntity.ok(course);
	}
	@GetMapping("/course/{courseId}")
	public ResponseEntity<?> getToolsByCourse(@PathVariable Long courseId) {
		List<SoftwareToolsCourse> course = courseService.getToolsByCourse(courseId);
		return ResponseEntity.ok(course);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllTools(){
		List<SoftwareToolsCourse> courses = courseService.getAllTools();
		return ResponseEntity.ok(courses);
	}
	@PutMapping("/edit/{id}")
	public ResponseEntity<?> ediTool(@PathVariable Long id, @RequestBody SoftwareToolsCourse tool) {
		SoftwareToolsCourse course= courseService.editTool(id,tool);
		return new ResponseEntity<>(course,HttpStatus.OK);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteTool(@PathVariable Long id) {
		courseService.deleteTool(id);
		return ResponseEntity.ok("deleted");
	}
}
