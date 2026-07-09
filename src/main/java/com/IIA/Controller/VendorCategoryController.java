package com.IIA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Models.VendorCategory;
import com.IIA.Payloads.AddCategoryRequest;
import com.IIA.Service.VendorCategoryService;

@RestController
@RequestMapping("/vendor-category")
public class VendorCategoryController {

	@Autowired
	private VendorCategoryService categoryService;

//	@PostMapping("/add/{vendorId}/category/{categoryId}")
//	public ResponseEntity<?> addCategoryByVendor(@PathVariable Long vendorId, @PathVariable Long categoryId) {
//		VendorCategory vendorCategory = categoryService.addCategoryByVendor(vendorId, categoryId);
//		return new ResponseEntity<>(vendorCategory, HttpStatus.CREATED);
//	}
	@PostMapping("/{vendorId}/category")
    public ResponseEntity<?> addCategoryToVendor(
            @PathVariable Long vendorId,
            @RequestBody AddCategoryRequest req
    ) {
        VendorCategory vc = categoryService.addCategoryByVendor(vendorId, req.getCategoryId());
//        VendorCategoryDTO dto = VendorCategoryService.toDto(vc);
        return new ResponseEntity<>(vc, HttpStatus.CREATED);
    }

	@GetMapping("/get/{categoryId}")
	public ResponseEntity<?> getCategory(@PathVariable Long categoryId) {
		VendorCategory category = categoryService.getCategory(categoryId);
		return ResponseEntity.ok(category);
	}

	@GetMapping("/all")
	public ResponseEntity<?> getAllCategory() {
		List<VendorCategory> category = categoryService.getAllCategory();
		return new ResponseEntity<>(category, HttpStatus.ACCEPTED);
	}
	@GetMapping("/{vendorId}")
	public ResponseEntity<?> getVendorCategory(@PathVariable Long vendorId) {
		List<VendorCategory> categories = categoryService.getVendorCategory(vendorId);
		return ResponseEntity.ok(categories);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
		categoryService.deleteCategory(id);
		return ResponseEntity.ok().build();
	}
}
