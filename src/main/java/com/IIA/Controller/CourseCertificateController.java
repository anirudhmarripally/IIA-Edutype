package com.IIA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Models.CourseCertificate;
import com.IIA.Repositories.CourseCertificateRepository;
import com.IIA.Repositories.CourseRegisterItemrepository;
import com.IIA.Service.CourseCertificateService;

@RestController
@RequestMapping("/certificate")
public class CourseCertificateController {
	
	@Autowired
	private CourseCertificateService certificateService;
	
	@Autowired
	private CourseRegisterItemrepository courseRegisterItemRepository;
	
	@Autowired
	private CourseCertificateRepository courseCertificateRepository;

//	@PostMapping("/certificate")
//	public ResponseEntity<?> uploadCertificate(@RequestBody CourseCertificateRequest request) {
//	    CourseRegisterItem item = courseRegisterItemRepository.findById(request.getCourseRegisterItemId())
//	            .orElseThrow(() -> new ResourceNotFoundException("Course Register Item not found"));
//
//	    CourseCertificate certificate = new CourseCertificate();
//	    certificate.setCertificateTittle(request.getCertificateTitle());
//	    certificate.setIssuedDate(request.getIssuedDate());
//	    certificate.setCertificatePdf(request.getCertificatePdf());
//	    certificate.setCourseRegisterItem(item);
//
//	    courseCertificateRepository.save(certificate);
//
//	    return ResponseEntity.status(HttpStatus.CREATED).body("Certificate uploaded successfully");
//	}


	@GetMapping("/user/{userId}/certificates")
	public ResponseEntity<?> getUserCertificates(@PathVariable Long userId) {
	    return ResponseEntity.ok(certificateService.getUserCertificates(userId));
	}
	@PostMapping("/add/{itemId}")
	public ResponseEntity<?> addUserCertificate(@PathVariable Long itemId,@RequestBody CourseCertificate certificate) {
		CourseCertificate courseCertificate = certificateService.addUserCertificate(itemId,certificate);
		return new ResponseEntity<>(courseCertificate,HttpStatus.CREATED);
	}
	@PostMapping("/send/{vendorId}")
	public ResponseEntity<String> sendCertificatesByVendor(
	        @PathVariable Long vendorId,
	        @RequestBody List<Long> certificateIds
	) {
	    certificateService.sendCertificatesByVendor(vendorId, certificateIds);
	    return ResponseEntity.ok("Certificates sent successfully by vendor " + vendorId);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllCertificates() {
		List<CourseCertificate> certificates = certificateService.getAllCertificates();
		return ResponseEntity.ok(certificates);
	}
	@GetMapping("/vendor/{vendorId}")
	public ResponseEntity<?> getCertificatesByVendor(@PathVariable Long vendorId) {
		List<CourseCertificate> certificates = certificateService.getCertificatesByVendor(vendorId);
		return ResponseEntity.ok(certificates);
	}
}
