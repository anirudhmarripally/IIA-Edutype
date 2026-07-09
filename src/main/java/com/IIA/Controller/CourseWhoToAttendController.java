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

import com.IIA.Models.CourseWhoToAttend;
import com.IIA.Service.CourseWhoToAttendService;

@RestController
@RequestMapping("/who-to-attend")
public class CourseWhoToAttendController {

	@Autowired
	private CourseWhoToAttendService attendService;
	
	@PostMapping("/add/{courseId}")
	public ResponseEntity<?> addData(@PathVariable Long courseId,@RequestBody CourseWhoToAttend attend) {
		CourseWhoToAttend toAttend = attendService.addData(courseId,attend);
		return new ResponseEntity<>(toAttend,HttpStatus.ACCEPTED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getAttends(@PathVariable Long id){
		CourseWhoToAttend attend = attendService.getAttend(id);
		return ResponseEntity.ok(attend);
	}
	@GetMapping("/course/{courseId}")
	public ResponseEntity<?> getByCourse(@PathVariable Long courseId) {
		List<CourseWhoToAttend> attend = attendService.getByCourse(courseId);
		return ResponseEntity.ok(attend);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllAttend(){
		List<CourseWhoToAttend> attend = attendService.getAllAttend();
		return ResponseEntity.ok(attend);
	}
	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editAttend(@PathVariable Long id,@RequestBody CourseWhoToAttend attend) {
		CourseWhoToAttend toAttend = attendService.editAttend(id,attend);
		return new ResponseEntity<>(toAttend,HttpStatus.ACCEPTED);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteAttend(@PathVariable Long id) {
		attendService.deleteAttend(id);
		return ResponseEntity.ok("deleted");
	}
}
