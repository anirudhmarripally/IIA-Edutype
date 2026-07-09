package com.IIA.Service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.CourseCategory;
//import com.IIA.Models.CourseCurriculum;
import com.IIA.Models.CourseProgram;
//import com.IIA.Models.CourseProgramExtra;
//import com.IIA.Models.CourseTeam;
//import com.IIA.Models.CourseTestimonials;
//import com.IIA.Models.CourseUrls;
import com.IIA.Models.Vendor;
import com.IIA.Models.VendorCategory;
import com.IIA.Repositories.CourseCategoryRepository;
import com.IIA.Repositories.CourseProgramRepository;
import com.IIA.Repositories.VendorCategoryRepository;
import com.IIA.Repositories.VendorRepository;

import jakarta.transaction.Transactional;

@Service
public class CourseProgramService {
	@Autowired
	private CourseProgramRepository courseProgramRepository;

	@Autowired
	private VendorCategoryRepository categoryRepository;

	@Autowired
	private VendorRepository vendorRepository;

	@Transactional
	public CourseProgram createCourseProgram(Long vendorId, CourseProgram courseProgram) {
		Vendor vendor = vendorRepository.findById(vendorId)
				.orElseThrow(() -> new ResourceNotFoundException("vendor not found " + vendorId));

		courseProgram.setVendor(vendor);
		courseProgram.setCompanyLogo(vendor.getVendorBanner().getCompanyLogo());

		return courseProgramRepository.save(courseProgram);
	}

	public void uploadBrochureFile(Long id, MultipartFile file) {
		CourseProgram cp = getCourseProgramById(id);

		try {
			cp.setBrochureFile(file.getBytes());
//			cp.setBrochureFileName(file.getOriginalFilename());
//			cp.setBrochureFileType(file.getContentType());
			courseProgramRepository.save(cp);
		} catch (IOException e) {
			throw new RuntimeException("Error processing brochure file", e);
		}
	}

	@Transactional
	public CourseProgram getCourseProgramById(Long id) {
		CourseProgram cp = courseProgramRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
//	    System.out.println("Curriculum size: " + cp.getCurriculum().size());
//	    System.out.println("Extra fields: " + cp.getExtraFields().size());
		return cp;
	}

	@Transactional
	public List<CourseProgram> getAllCoursePrograms() {
		List<CourseProgram> list = courseProgramRepository.findAll();
//	    for (CourseProgram cp : list) {
//	        Hibernate.initialize(cp.getCurriculum());
//	        Hibernate.initialize(cp.getCourseTestimonials());
//	        Hibernate.initialize(cp.getTeam());
//	        Hibernate.initialize(cp.getExtraFields());
//	        Hibernate.initialize(cp.getUrl());
//	        // etc.
//	    }
		return list;
	}

	public CourseProgram updateCourseProgram(Long id, CourseProgram courseProgram) {
		CourseProgram existing = getCourseProgramById(id);

		// Update fields
//		if (courseProgram.getProgramType() != null) {
//			existing.setProgramType(courseProgram.getProgramType());
//		}
		if (courseProgram.getTitle() != null) {
			existing.setTitle(courseProgram.getTitle());
		}
		if (courseProgram.getDescription() != null) {
			existing.setDescription(courseProgram.getDescription());
		}
		if (courseProgram.getDescriptionImage() != null) {
			existing.setDescriptionImage(courseProgram.getDescriptionImage());
		}
		if (courseProgram.getDescriptionVideo() != null) {
			existing.setDescriptionVideo(courseProgram.getDescriptionVideo());
		}
		if (courseProgram.getPrice() != null) {
			existing.setPrice(courseProgram.getPrice());
		}
//		if (existing.getPriceImage() != null) {
//			existing.setPriceImage(courseProgram.getPriceImage());
//		}
//		if (courseProgram.getPriceVideo() != null) {
//			existing.setPriceVideo(courseProgram.getPriceVideo());
//		}
		if (courseProgram.getMode() != null) {
			existing.setMode(courseProgram.getMode());
		}
//		if (courseProgram.getModeImage() != null) {
//			existing.setModeImage(courseProgram.getModeImage());
//		}
//		if (courseProgram.getModeVideo() != null) {
//			existing.setModeVideo(courseProgram.getModeVideo());
//		}
		if (courseProgram.getStartDate() != null) {
			existing.setStartDate(courseProgram.getStartDate());
		}
		if (courseProgram.getEndDate() != null) {
			existing.setEndDate(courseProgram.getEndDate());
		}
		if (courseProgram.getDuration() != null) {
			existing.setDuration(courseProgram.getDuration());
		}
		if (courseProgram.getGst() != null) {
			existing.setGst(courseProgram.getGst());
		}
		if (courseProgram.getLocation() != null) {
			existing.setLocation(courseProgram.getLocation());
		}
		if (courseProgram.getSkills() != null) {
			existing.setSkills(courseProgram.getSkills());
		}
		if (courseProgram.getExperience() != null) {
			existing.setExperience(courseProgram.getExperience());
		}
		// Collections update logic can be more sophisticated (e.g., clear & re-add)
//		if (courseProgram.getExtraFields() != null) {
//			existing.getExtraFields().addAll(courseProgram.getExtraFields());
//		}
//
//		if (courseProgram.getCurriculum() != null) {
//			existing.getCurriculum().addAll(courseProgram.getCurriculum());
//		}
//
//		if (courseProgram.getUrl() != null) {
//			existing.getUrl().addAll(courseProgram.getUrl());
//		}
//
//		if (courseProgram.getTeam() != null) {
//			existing.getTeam().addAll(courseProgram.getTeam());
//		}
//
//		if (courseProgram.getCourseTestimonials() != null) {
//			existing.getCourseTestimonials().addAll(courseProgram.getCourseTestimonials());
//		}
		if (courseProgram.getLanguage() != null) {
			existing.setLanguage(courseProgram.getLanguage());
		}
		return courseProgramRepository.save(existing);
	}

	public void deleteCourseProgram(Long id) {
		CourseProgram existing = getCourseProgramById(id);
		courseProgramRepository.delete(existing);
	}

	public List<CourseProgram> getByVendorId(Long vendorId) {
		List<CourseProgram> list = courseProgramRepository.findAllByVendor_VendorId(vendorId);
//	    for (CourseProgram cp : list) {
//	        Hibernate.initialize(cp.getCurriculum());
//	        Hibernate.initialize(cp.getCourseTestimonials());
//	        Hibernate.initialize(cp.getTeam());
//	        Hibernate.initialize(cp.getExtraFields());
//	        Hibernate.initialize(cp.getUrl());
//	        // etc.
//	    }
		return list;
	}

	public CourseProgram createCourseProgram(Long vendorId, Long categoryId, CourseProgram courseProgram) {
		Vendor vendor = vendorRepository.findById(vendorId)
				.orElseThrow(() -> new ResourceNotFoundException("vendor not found " + vendorId));
		VendorCategory category = categoryRepository.findById(categoryId)
				.orElseThrow(() -> new ResourceNotFoundException("category not found"));

		courseProgram.setVendorCategory(category);
		courseProgram.setVendor(vendor);
		courseProgram.setCompanyLogo(vendor.getVendorBanner().getCompanyLogo());

		return courseProgramRepository.save(courseProgram);
	}

	public List<CourseProgram> getByCategory(Long categoryId) {
		return courseProgramRepository.findByVendorCategoryId(categoryId);
	}

}
