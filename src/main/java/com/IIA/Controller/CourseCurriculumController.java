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

import com.IIA.Models.CourseCurriculum;
import com.IIA.Models.SubCurriculum;
import com.IIA.Service.CourseCurriculumService;

@RestController
@RequestMapping("/curriculum")
public class CourseCurriculumController {

	@Autowired
	private CourseCurriculumService curriculumService;
	
	@PostMapping("/add-one/{courseId}")
	public ResponseEntity<?> addOneCurriculumWithSub(@PathVariable Long courseId,
	                                                 @RequestBody CourseCurriculum curriculum) {
	    CourseCurriculum saved = curriculumService.addCurriculumWithSubtopics(courseId, curriculum);
	    return new ResponseEntity<>(saved, HttpStatus.CREATED);
	}

	@GetMapping("/course/{courseId}")
	public ResponseEntity<?> getByCourseId(@PathVariable Long courseId) {
		List<CourseCurriculum> curriculums = curriculumService.getBycourseId(courseId);
		return ResponseEntity.ok(curriculums);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getCurriculum(@PathVariable Long id) {
		CourseCurriculum courseCurriculum = curriculumService.getCurriculum(id);
		return ResponseEntity.ok(courseCurriculum);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllCurriculum(){
		List<CourseCurriculum> courseCurriculum = curriculumService.getAllCurriculum();
		return ResponseEntity.ok(courseCurriculum);
	}
	@PutMapping("/update/{curriculumId}")
	public ResponseEntity<?> updateCurriculum(@PathVariable Long curriculumId, @RequestBody CourseCurriculum updatedCurriculum) {
	    CourseCurriculum curriculum = curriculumService.updateCurriculum(curriculumId, updatedCurriculum);
	    return new ResponseEntity<>(curriculum, HttpStatus.OK);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteCurriculum(@PathVariable Long id) {
		curriculumService.deleteCurriculum(id);
		return ResponseEntity.ok("deleted");
	}
	
	// subcurriculum
	
	@GetMapping("/sub-curriculum/{id}")
	public ResponseEntity<?> getSubCurriculum(@PathVariable Long id) {
		SubCurriculum subCurriculum = curriculumService.getSubCurriculum(id);
		return ResponseEntity.ok(subCurriculum);
	}
	@GetMapping("/sub-curriculum/all")
	public ResponseEntity<?> getAllSubCurriculum() {
		List<SubCurriculum> curriculums = curriculumService.getAllSubCurriculum();
		return ResponseEntity.ok(curriculums);
	}
	@PutMapping("/sub-curriculum/edit/{id}")
	public ResponseEntity<?> editSubCurriculum(@PathVariable Long id,@RequestBody SubCurriculum subCurriculum) {
		SubCurriculum curriculum = curriculumService.editSubCurriculum(id,subCurriculum);
		return new ResponseEntity<>(curriculum, HttpStatus.ACCEPTED);
	}
	@DeleteMapping("/sub-curriculum/delete/{id}")
	public ResponseEntity<?> deleteSubCurriculum(@PathVariable Long id) {
		curriculumService.deleteSubCurriculum(id);
		return ResponseEntity.ok("deleted");
	}

}
