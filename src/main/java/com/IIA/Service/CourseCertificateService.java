package com.IIA.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.EnumCollections.CertificateStatus;
import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.CourseCertificate;
import com.IIA.Models.CourseRegister;
import com.IIA.Models.CourseRegisterItem;
import com.IIA.Models.User;
import com.IIA.Repositories.CourseCertificateRepository;
import com.IIA.Repositories.CourseProgramRepository;
import com.IIA.Repositories.CourseRegisterItemrepository;
import com.IIA.Repositories.CourseRegisterRepository;
import com.IIA.Repositories.UserRepository;
import com.IIA.UtilSecurity.EmailService;

import jakarta.transaction.Transactional;

@Service
public class CourseCertificateService {
	
	@Autowired
	private CourseProgramRepository courseProgramRepository;
	
	@Autowired
	private CourseRegisterItemrepository courseRegisterItemRepository;
	
	@Autowired
	private CourseCertificateRepository certificateRepository;
	
	@Autowired
	private EmailService emailService;
	
	@Autowired
	private UserRepository userRepository;
//	
//	@Transactional
//	public List<CourseCertificate> generateCertificatesForRegisters(Long vendorId, List<Long> registerIds) {
//	    List<CourseRegister> registers = courseRegisterRepository.findAllById(registerIds);
//
//	    List<CourseCertificate> generated = new ArrayList<>();
//
//	    for (CourseRegister reg : registers) {
//	        // Verify vendor owns this course
//	        Long courseVendorId = reg.getItems().get(0).getVendorId();
//	        if (!courseVendorId.equals(vendorId)) {
//	            throw new RuntimeException("Unauthorized to issue certificate for this register");
//	        }
//
//	        // Generate certificate (PDF or URL)
//	        CourseCertificate cert = new CourseCertificate();
//	        cert.setUserId(reg.getUserId());
//	        cert.setCourseId(reg.getItems().get(0).getCourseId());
//	        cert.setIssuedDate(LocalDate.now());
//	        cert.setCertificateUrl("/certificates/" + reg.getUserId() + "_" + reg.getId() + ".pdf");
//
//	        certificateRepository.save(cert);
//	        generated.add(cert);
//
//	        // Optionally mark registration as COMPLETED
//	        reg.setAttended(true);
//	        courseRegisterRepository.save(reg);
//	    }
//
//	    return generated;
//	}

	public List<CourseCertificate> getUserCertificates(Long userId) {
    return certificateRepository.findByUserId(userId);
}

//	public CourseCertificate addUserCertificate(Long itemId, CourseCertificate certificate) {
//		CourseRegisterItem item = courseRegisterRepository.findById(itemId).orElseThrow(() -> new ResourceNotFoundException("course not found for this user"));
//		certificate.setCourseRegisterItem(item);
//		certificate.setName(item.getCourseRegister().getName());
//		certificate.setUserId(item.getCourseRegister().getUserId());
//		certificate.setVendorId(item.getVendorId());
//		certificate.setEmail(item.getCourseRegister().getEmail());
//		certificate.setPhoneNumber(item.getCourseRegister().getPhoneNumber());
//		certificate.setIssuedDate(LocalDate.now());
//		return certificateRepository.save(certificate);
//	}
	public CourseCertificate addUserCertificate(Long itemId, CourseCertificate certificate) {
	    // 1️⃣ Fetch the register item
	    CourseRegisterItem item = courseRegisterItemRepository.findById(itemId)
	        .orElseThrow(() -> new ResourceNotFoundException("Course item not found for this user"));

	    // 2️⃣ Map certificate details
	    CourseRegister register = item.getCourseRegister();
	    User user = userRepository.findById(register.getUserId())
	        .orElseThrow(() -> new ResourceNotFoundException("User not found"));

	    certificate.setCourseRegisterItem(item);
	    certificate.setName(user.getName());
	    certificate.setUserId(register.getUserId());
	    certificate.setVendorId(item.getVendorId());
	    certificate.setEmail(user.getEmail());
	    certificate.setPhoneNumber(user.getPhoneNumber());
	    certificate.setIssuedDate(LocalDate.now());
	    certificate.setCourseId(item.getCourseId());
	    certificate.setStatus(CertificateStatus.ISSUED);

	    // 3️⃣ Ensure status is set
	    if (certificate.getStatus() == null) {
	        certificate.setStatus(CertificateStatus.ISSUED);
	    }

	    return certificateRepository.save(certificate);
	}

	
//	@Transactional
//	public void sendCertificatesByVendor(Long vendorId, List<Long> certificateIds) {
//	    if (certificateIds == null || certificateIds.isEmpty()) {
//	        throw new RuntimeException("No certificate IDs provided.");
//	    }
//
//	    List<CourseCertificate> certificates = certificateRepository.findAllById(certificateIds);
//
//	    // ✅ Validate that all certificates belong to the same vendor
//	    for (CourseCertificate certificate : certificates) {
//	        if (!certificate.getVendorId().equals(vendorId)) {
//	            throw new RuntimeException("Certificate ID " + certificate.getId() +
//	                                       " does not belong to vendor " + vendorId);
//	        }
//	    }
//
//	    // ✅ Send all certificates
//	    for (CourseCertificate certificate : certificates) {
//	        if (certificate.getCertificatePdf() == null) {
//	            throw new RuntimeException("Certificate PDF not found for ID: " + certificate.getId());
//	        }
//
//	        emailService.sendEmailWithAttachment(
//	                certificate.getEmail(),
//	                "Your Course Certificate: " + certificate.getCertificateTittle(),
//	                "Dear " + certificate.getName() + ",\n\nCongratulations! Please find your course certificate attached.",
//	                certificate.getCertificatePdf(),
//	                "certificate-" + certificate.getId() + ".pdf"
//	        );
//
//	        // Optionally update status
//	        certificate.setStatus(CertificateStatus.ISSUED);
//	    }
//
//	    certificateRepository.saveAll(certificates);
//	}
	@Transactional
	public void sendCertificatesByVendor(Long vendorId, List<Long> certificateIds) {
	    if (certificateIds == null || certificateIds.isEmpty()) {
	        throw new RuntimeException("No certificate IDs provided.");
	    }

	    List<CourseCertificate> certificates = certificateRepository.findAllById(certificateIds);

	    // ✅ Validate vendor
	    for (CourseCertificate certificate : certificates) {
	        if (!certificate.getVendorId().equals(vendorId)) {
	            throw new RuntimeException("Certificate ID " + certificate.getId() +
	                    " does not belong to vendor " + vendorId);
	        }
	    }

	    // ✅ Send emails with attachments
	    for (CourseCertificate certificate : certificates) {
	        emailService.sendEmailWithAttachment(
	                certificate.getEmail(),
	                "Your Course Certificate: " + certificate.getCertificateTittle(),
	                "Dear " + certificate.getName() + ",\n\nCongratulations! Please find your course certificate attached.",
	                certificate.getCertificatePdf(),
	                "certificate-" + certificate.getId() + ".pdf"
	        );

	        certificate.setStatus(CertificateStatus.ISSUED);
	    }

	    certificateRepository.saveAll(certificates);
	}

	public List<CourseCertificate> getAllCertificates() {
		return certificateRepository.findAll();
	}

	public List<CourseCertificate> getCertificatesByVendor(Long vendorId) {
		return certificateRepository.findByVendorId(vendorId);
	}


}
