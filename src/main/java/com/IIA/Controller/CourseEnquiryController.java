package com.IIA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Models.CourseEnquiry;
import com.IIA.Payloads.CourseEnquiryRequest;
import com.IIA.Repositories.CourseProgramRepository;
import com.IIA.Service.CourseEnquiryService;
import com.IIA.UtilSecurity.EmailService;

@RestController
@RequestMapping("/enquiry")
public class CourseEnquiryController {
	
	@Autowired
	private CourseEnquiryService enquiryService;
	
	@Autowired
	private CourseProgramRepository programRepository;
	
	@Autowired
	private EmailService emailService;
	
	@PostMapping("/create")
    public ResponseEntity<CourseEnquiry> createEnquiry(@RequestBody CourseEnquiryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(enquiryService.createEnquiry(request));
    }
	@PostMapping("/add/{courseId}")
	public ResponseEntity<?> addEnquiry(@PathVariable Long courseId,@RequestBody CourseEnquiry enquiry) {
		CourseEnquiry courseEnquiry = enquiryService.addEnquiry(courseId,enquiry);
		return new ResponseEntity<>(courseEnquiry,HttpStatus.CREATED);
	}

    @GetMapping("/vendor/{vendorId}")
    public ResponseEntity<List<CourseEnquiry>> getVendorEnquiries(@PathVariable Long vendorId) {
        return ResponseEntity.ok(enquiryService.getEnquiriesForVendor(vendorId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<CourseEnquiry>> getUserEnquiries(@PathVariable Long userId) {
        return ResponseEntity.ok(enquiryService.getEnquiriesByUser(userId));
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllEnquiries() {
    	List<CourseEnquiry> enquiries = enquiryService.getAllEnquiries();
    	return ResponseEntity.ok(enquiries);
    }
    @PutMapping("/{enquiryId}/respond")
    public ResponseEntity<CourseEnquiry> respondEnquiry(@PathVariable Long enquiryId, @RequestParam String response) {
        return ResponseEntity.ok(enquiryService.respondToEnquiry(enquiryId, response));
    }


}
