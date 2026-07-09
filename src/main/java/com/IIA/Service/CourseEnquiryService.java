package com.IIA.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.CourseEnquiry;
import com.IIA.Models.CourseProgram;
import com.IIA.Models.User;
import com.IIA.Models.Vendor;
import com.IIA.Payloads.CourseEnquiryRequest;
import com.IIA.Repositories.CourseEnquiryRepository;
import com.IIA.Repositories.CourseProgramRepository;
import com.IIA.Repositories.UserRepository;

@Service
public class CourseEnquiryService {
	
	@Autowired
	private CourseEnquiryRepository enquiryRepo;
	
	@Autowired
	private CourseProgramRepository courseRepo;
	
	@Autowired
	private UserRepository userRepository;
	
	public CourseEnquiry createEnquiry(CourseEnquiryRequest request) {
		User user = userRepository.findById(request.getUserId()).orElseThrow(() -> new ResourceNotFoundException("user not found"));
		
        CourseProgram course = courseRepo.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        Vendor vendor = course.getVendor();

        CourseEnquiry enquiry = new CourseEnquiry();
        enquiry.setUserId(request.getUserId());
        enquiry.setCourse(course);
        enquiry.setVendor(vendor);
        enquiry.setMessage(request.getMessage());
        enquiry.setCreatedAt(LocalDateTime.now());
        enquiry.setEmail(user.getEmail());
        enquiry.setName(user.getName());
        enquiry.setPhoneNumber(user.getPhoneNumber());

        return enquiryRepo.save(enquiry);
    }

    public List<CourseEnquiry> getEnquiriesForVendor(Long vendorId) {
        return enquiryRepo.findByVendorVendorId(vendorId);
    }

    public List<CourseEnquiry> getEnquiriesByUser(Long userId) {
        return enquiryRepo.findByUserId(userId);
    }

    public CourseEnquiry respondToEnquiry(Long enquiryId, String response) {
        CourseEnquiry enquiry = enquiryRepo.findById(enquiryId)
                .orElseThrow(() -> new ResourceNotFoundException("Enquiry not found"));
        enquiry.setVendorResponse(response);
        enquiry.setResolved(true);
        return enquiryRepo.save(enquiry);
    }

	public CourseEnquiry addEnquiry(Long courseId,CourseEnquiry enquiry) {
		CourseProgram course = courseRepo.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        Vendor vendor = course.getVendor();
        enquiry.setCourse(course);
        enquiry.setVendor(vendor);
        enquiry.setCreatedAt(LocalDateTime.now());
		return enquiryRepo.save(enquiry);
	}

	public List<CourseEnquiry> getAllEnquiries() {
		return enquiryRepo.findAll();
	}


}
