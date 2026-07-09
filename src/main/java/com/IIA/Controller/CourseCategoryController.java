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

import com.IIA.Models.CourseCategory;
import com.IIA.Service.CourseCategoryService;

@RestController
@RequestMapping("/category")
public class CourseCategoryController {

	@Autowired
	private CourseCategoryService categoryService;
	
	@PostMapping("/add/{adminId}")
	public ResponseEntity<?> addCategory(@PathVariable Long adminId, @RequestBody CourseCategory category) {
		CourseCategory courseCategory = categoryService.addCategory(adminId,category);
		return new ResponseEntity<>(courseCategory,HttpStatus.ACCEPTED);
	}
	@GetMapping("/admin/{adminId}")
	public ResponseEntity<?> getCategoryByAdmin(@PathVariable Long adminId) {
		List<CourseCategory> categories = categoryService.getCategoryByAdmin(adminId);
		return ResponseEntity.ok(categories);
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getCategory(@PathVariable Long id) {
		CourseCategory category = categoryService.getCategory(id);
		return ResponseEntity.ok(category);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getCategories() {
		List<CourseCategory> categories = categoryService.getCategories();
		return ResponseEntity.ok(categories);
	}
	@PutMapping("/edit/{id}")
	public ResponseEntity<?> editCatgory(@PathVariable Long id, @RequestBody CourseCategory category) {
		CourseCategory courseCategory = categoryService.editCategory(id,category);
		return new ResponseEntity<>(courseCategory,HttpStatus.ACCEPTED);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteCatgory(@PathVariable Long id) {
		categoryService.deleteCategory(id);
		return ResponseEntity.ok().build();
	}
}
