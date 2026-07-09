package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.AdminUser;
import com.IIA.Models.CourseCategory;
import com.IIA.Repositories.AdminUserRepository;
import com.IIA.Repositories.CourseCategoryRepository;

@Service
public class CourseCategoryService {
	
	@Autowired
	private CourseCategoryRepository categoryRepository;
	
	@Autowired
	private AdminUserRepository adminUserRepository;

	public CourseCategory addCategory(Long adminId, CourseCategory category) {
		AdminUser adminUser = adminUserRepository.findById(adminId).orElseThrow(() -> new ResourceNotFoundException("admin not found"));
		category.setAdminId(adminId);
		return categoryRepository.save(category);
	}

	public List<CourseCategory> getCategoryByAdmin(Long adminId) {
		return categoryRepository.findByAdminId(adminId);
	}

	public CourseCategory getCategory(Long id) {
		return categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("category not found"));
	}

	public CourseCategory editCategory(Long id, CourseCategory category) {
		CourseCategory courseCategory = categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("category not found"));
		if(category.getCategoryName()!=null) {
			courseCategory.setCategoryName(category.getCategoryName());
		}
		if(category.getCategoryImage()!=null) {
			courseCategory.setCategoryImage(category.getCategoryImage());
		}
		return categoryRepository.save(courseCategory);
	}

	public void deleteCategory(Long id) {
		CourseCategory category = categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("category not found"));
		categoryRepository.deleteById(id);
	}

	public List<CourseCategory> getCategories() {
		return categoryRepository.findAll();
	}

}
