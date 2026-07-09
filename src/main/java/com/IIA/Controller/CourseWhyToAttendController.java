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

import com.IIA.Models.CourseWhyToAttend;
import com.IIA.Service.CourseWhyToAttendService;

@RestController
@RequestMapping("/why-to-attend")
public class CourseWhyToAttendController {

	@Autowired
	private CourseWhyToAttendService attendService;
	
	@PostMapping("/add/{courseId}")
	public ResponseEntity<?> addByCourse(@PathVariable Long courseId, @RequestBody CourseWhyToAttend attend) {
		CourseWhyToAttend toAttend = attendService.addByCourse(courseId,attend);
		return new ResponseEntity<>(toAttend,HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getAttend(@PathVariable Long id) {
		CourseWhyToAttend attend = attendService.getAttend(id);
		return ResponseEntity.ok(attend);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllAttend(){
		List<CourseWhyToAttend> attends  = attendService.getAllAttend();
		return ResponseEntity.ok(attends);
	}
	@GetMapping("/course/{courseId}")
	public ResponseEntity<?> getAttendByCourse(@PathVariable Long courseId) {
		List<CourseWhyToAttend> attends = attendService.getAttendByCourse(courseId);
		return ResponseEntity.ok(attends);
	}
	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editAttend(@PathVariable Long id, @RequestBody CourseWhyToAttend attend) {
		CourseWhyToAttend toAttend = attendService.editAttend(id,attend);
		return new ResponseEntity<>(toAttend,HttpStatus.OK);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteAttend(@PathVariable Long id) {
		attendService.deleteAttend(id);
		return ResponseEntity.ok("deleted");
	}
}
