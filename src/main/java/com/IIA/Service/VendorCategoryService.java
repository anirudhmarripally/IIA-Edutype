package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.CourseCategory;
import com.IIA.Models.Vendor;
import com.IIA.Models.VendorCategory;
import com.IIA.Repositories.CourseCategoryRepository;
import com.IIA.Repositories.VendorCategoryRepository;
import com.IIA.Repositories.VendorRepository;

@Service
public class VendorCategoryService {

	@Autowired
	private VendorCategoryRepository categoryRepository;

	@Autowired
	private VendorRepository vendorRepository;

	@Autowired
	private CourseCategoryRepository courseCategoryRepository;

//	public VendorCategory addCategoryByVendor(Long vendorId, Long categoryId) {
//		Vendor vendor = vendorRepository.findById(vendorId)
//				.orElseThrow(() -> new ResourceNotFoundException("vendor not found"));
//
//		CourseCategory courseCategory = courseCategoryRepository.findById(categoryId)
//				.orElseThrow(() -> new ResourceNotFoundException("category not found"));
//
//		VendorCategory category = new VendorCategory();
//		category.setVendorId(vendorId);
//		category.setCategoryName(courseCategory.getCategoryName());
//		category.setCategoryImage(courseCategory.getCategoryImage());
//		category.setIndustryType(courseCategory.getIndustryType());
//		category.setProgramType(courseCategory.getProgramType());
//		category.setCourseCategory(courseCategory);
//
//		return categoryRepository.save(category);
//
//	}
	 public VendorCategory addCategoryByVendor(Long vendorId, Long categoryId) {
	        Vendor vendor = vendorRepository.findById(vendorId)
	            .orElseThrow(() -> new ResourceNotFoundException("Vendor not found with ID: " + vendorId));

	        CourseCategory adminCat = courseCategoryRepository.findById(categoryId)
	            .orElseThrow(() -> new ResourceNotFoundException("CourseCategory not found with ID: " + categoryId));

	        VendorCategory vc = new VendorCategory();
	        vc.setVendorId(vendorId);
	        vc.setCategoryName(adminCat.getCategoryName());
	        vc.setCategoryImage(adminCat.getCategoryImage());
	        vc.setProgramType(adminCat.getProgramType());
	        vc.setIndustryType(adminCat.getIndustryType());
	        vc.setCourseCategory(adminCat);

	        return categoryRepository.save(vc);
	    }

	public VendorCategory getCategory(Long categoryId) {
		return categoryRepository.findById(categoryId)
				.orElseThrow(() -> new ResourceNotFoundException("category not found"));
	}

	public List<VendorCategory> getAllCategory() {
		return categoryRepository.findAll();
	}

	public void deleteCategory(Long id) {
		VendorCategory category = categoryRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("category not found"));
		categoryRepository.delete(category);

	}

	public List<VendorCategory> getVendorCategory(Long vendorId) {
		return categoryRepository.findByVendorId(vendorId);
	}

}
