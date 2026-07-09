package com.IIA.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Models.VendorEnquiry;
import com.IIA.Service.VendorEnquiryService;
import com.IIA.UtilSecurity.JwtTokenProvider;

import jakarta.validation.Valid;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/vendor-enquiries")
public class VendorEnquiryController {
	private final VendorEnquiryService vendorEnquiryService;
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;
   
    @Autowired
    public VendorEnquiryController(VendorEnquiryService vendorEnquiryService) {
        this.vendorEnquiryService = vendorEnquiryService;
    }

    @GetMapping("/getpayments/{vendorId}")
    public ResponseEntity<?> getgetVendorWithPayments(@PathVariable Long vendorId){
    	Optional<VendorEnquiry> enquiry = vendorEnquiryService.getVendorWithPayments(vendorId);
    	return ResponseEntity.ok(enquiry);
    }
    

    @PostMapping("/addenquiry")
    public ResponseEntity<VendorEnquiry> postVendorEnquiry(
            @RequestBody VendorEnquiry enquiry) {
        VendorEnquiry created = vendorEnquiryService.postVendorEnquiry(enquiry);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }
    
    /** READ ALL */
    @GetMapping("/getall")
    public ResponseEntity<?> list() {
    	List<VendorEnquiry> enquiry = vendorEnquiryService.getAllEnquiries();
        return ResponseEntity.ok(enquiry);
    }

    /** READ ONE */
    @GetMapping("/{id}")
    public ResponseEntity<VendorEnquiry> getOne(@PathVariable Long id) {
    	VendorEnquiry enquiry = vendorEnquiryService.getEnquiryById(id);
        return ResponseEntity.ok(enquiry);
    }

    /** UPDATE */
    @PutMapping("/edit/{id}")
    public ResponseEntity<VendorEnquiry> update(
            @PathVariable Long id,
            @Valid @RequestBody VendorEnquiry enquiry) {
        try {
            VendorEnquiry updated = vendorEnquiryService.updateEnquiry(id, enquiry);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    /** DELETE */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
    	vendorEnquiryService.deleteEnquiry(id);
        return ResponseEntity.noContent().build();
    }
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody LoginDto request) {
//        Optional<VendorEnquiry> optionalVendor =
//        		vendorEnquiryService.login(request.getUserName(), request.getPassword());
//
//        if (optionalVendor.isPresent()) {
//        	VendorEnquiry vendor = optionalVendor.get();
//            vendor.setPassword(null);  // hide password
//            return ResponseEntity.ok(vendor);
//        } else {
//            return ResponseEntity.status(401).body("Invalid username or password");
//        }
//    }

    @PostMapping
    public ResponseEntity<VendorEnquiry> createUser(@Valid @RequestBody VendorEnquiry vendorEnquiry) {
    	VendorEnquiry newUser = vendorEnquiryService.createUser(vendorEnquiry);
        return new ResponseEntity<>(newUser, HttpStatus.CREATED);
    }

//    @PostMapping("/logins")
//    public ResponseEntity<AuthResponse> login(@RequestParam String username, @RequestParam String password) {
//        Authentication authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(username, password)
//        );
//        SecurityContextHolder.getContext().setAuthentication(authentication);
//        VendorEnquiry user = (VendorEnquiry) authentication.getPrincipal();
//
//        String token = jwtTokenProvider.generateToken(authentication);
//
//        return ResponseEntity.ok(new AuthResponse(token, user.getVendorId(), user.getRole()));
//    }

    @GetMapping("/get-employees/{vendorId}")
    public ResponseEntity<?> getEmployees(@PathVariable Long vendorId){
    	List<VendorEnquiry> employees = vendorEnquiryService.getEmployees(vendorId);
    	return ResponseEntity.ok(employees);
    }
    @GetMapping("/get-email")
    public ResponseEntity<?> getByEmail(@RequestParam String emailId){
    	VendorEnquiry enquiry = vendorEnquiryService.getByEmail(emailId);
    	return ResponseEntity.ok(enquiry);
    }
   
}
