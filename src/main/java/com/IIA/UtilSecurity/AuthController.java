package com.IIA.UtilSecurity;

import java.util.Map;
import java.util.Random;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.IIA.Helper.EnumCollections.PlanType;
import com.IIA.Models.AdminUser;
import com.IIA.Models.VendorEnquiry;
import com.IIA.Models.VendorEnquiry.RoleEnum;
import com.IIA.Repositories.AdminUserRepository;
import com.IIA.Repositories.VendorEnquiryRepository;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	private EmailService emailService;
	
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;
    
    @Autowired
    private VendorEnquiryRepository vendorEnquiryRepo;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private AdminUserRepository adminUserRepository;

//    @PostMapping("/login")
//    public ResponseEntity<?> authenticateUser(
//            @RequestParam String username,
//            @RequestParam String password) {
//
//        try {
//            // 🔐 Step 1: Authenticate
//            Authentication authentication = authenticationManager.authenticate(
//                    new UsernamePasswordAuthenticationToken(username, password)
//            );
//            SecurityContextHolder.getContext().setAuthentication(authentication);
//
//            // 🔑 Step 2: Generate JWT token
//            String token = jwtTokenProvider.generateToken(authentication);
//            System.out.println("Generated JWT: " + token);
//
//            // 🔍 Step 3: Get principal
//            Object principal = authentication.getPrincipal();
//
//            // 🛡️ Step 4: Super Admin / Admin
//            if (principal instanceof AdminUser adminUser) {
//                String role = (adminUser.getParentId() == null)
//                        ? "SUPER_DUPER_ADMIN"
//                        : "SUPER_ADMIN";
//
//                return ResponseEntity.ok(new SuperAdminResponse(token, adminUser.getId(), role));
//            }
//
//            // 🏪 Step 5: Vendor / Employee
//            if (principal instanceof CustomUserDetails userDetails) {
//                VendorEnquiry vendor = userDetails.getVendorEnquiry();
//                String role = vendor.getRole().name();
//                PlanType planType = null;
////                EmployeRole employeRole = null;
//                Long parentId = null;
////                Set<BusinessModule> modules = vendor.getBusinessModules();
//
//                if (vendor.getRole() == RoleEnum.VENDOR) {
//                    if (vendor.getVendorSubscription() != null) {
//                        planType = vendor.getVendorSubscription().getSubscriptionPlan().getPlanType();
//                    }
//                    return ResponseEntity.ok(new AuthResponse(token, vendor.getVendorId(), role, planType));
//                }
//
//                if (vendor.getRole() == RoleEnum.EMPLOYEE) {
//                    if (vendor.getParentId() != null) {
//                        VendorEnquiry parent = vendorEnquiryRepo.findById(vendor.getParentId()).orElse(null);
//                        if (parent != null && parent.getVendorSubscription() != null) {
//                            planType = parent.getVendorSubscription().getSubscriptionPlan().getPlanType();
////                            modules = vendor.getBusinessModules();
//                            parentId = vendor.getParentId();// 👈 this gets all modules
//                        }
//                    }
////                    employeRole = vendor.getEmployeRole();
//                    return ResponseEntity.ok(new EmployeeAuthResponse(token, vendor.getVendorId(),parentId, role, planType));
//                }
//
//            }
//
//            throw new RuntimeException("Unsupported principal type");
//
//        } catch (BadCredentialsException ex) {
//            return ResponseEntity.status(HttpServletResponse.SC_UNAUTHORIZED)
//                    .body(Map.of("error", "Invalid credentials", "message", ex.getMessage()));
//        } catch (Exception ex) {
//            return ResponseEntity.status(HttpServletResponse.SC_INTERNAL_SERVER_ERROR)
//                    .body(Map.of("error", "Internal server error", "message", ex.getMessage()));
//        }
//    }
    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(
            @RequestParam String username,
            @RequestParam String password) {

        try {
            // 🔐 Step 1: Authenticate
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );
            SecurityContextHolder.getContext().setAuthentication(authentication);

            // 🔑 Step 2: Generate JWT token
            String token = jwtTokenProvider.generateToken(authentication);
            System.out.println("Generated JWT: " + token);

            // 🔍 Step 3: Get principal
            Object principal = authentication.getPrincipal();

            // 🛡️ Step 4: Super Admin / Admin
            if (principal instanceof AdminUser adminUser) {
                String role = (adminUser.getParentId() == null)
                        ? "SUPER_DUPER_ADMIN"
                        : "SUPER_ADMIN";

                return ResponseEntity.ok(
                        new SuperAdminResponse(
                                token,
                                adminUser.getId(),
                                role
                        )
                );
            }

            // 🏪 Step 5: Vendor / Employee
            if (principal instanceof CustomUserDetails userDetails) {
                VendorEnquiry vendor = userDetails.getVendorEnquiry();
                String role = vendor.getRole().name();
                PlanType planType = null;
                Long parentId = null;

                if (vendor.getRole() == RoleEnum.VENDOR) {
                    if (vendor.getVendorSubscription() != null &&
                        vendor.getVendorSubscription().getSubscriptionPlan() != null) {
                        planType = vendor.getVendorSubscription()
                                .getSubscriptionPlan()
                                .getPlanType();
                    }

                    return ResponseEntity.ok(
                            new AuthResponse(
                                    token,
                                    vendor.getVendorId(),
                                    role,
                                    planType
                            )
                    );
                }

                if (vendor.getRole() == RoleEnum.EMPLOYEE) {
                    if (vendor.getParentId() != null) {
                        VendorEnquiry parent = vendorEnquiryRepo.findById(vendor.getParentId())
                                .orElse(null);
                        if (parent != null &&
                            parent.getVendorSubscription() != null &&
                            parent.getVendorSubscription().getSubscriptionPlan() != null) {
                            planType = parent.getVendorSubscription()
                                    .getSubscriptionPlan()
                                    .getPlanType();
                            parentId = parent.getVendorId();
                        }
                    }

                    return ResponseEntity.ok(
                            new EmployeeAuthResponse(
                                    token,
                                    vendor.getVendorId(),
                                    parentId,
                                    role,
                                    planType
                            )
                    );
                }
            }

            throw new RuntimeException("Unsupported principal type");

        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(HttpServletResponse.SC_UNAUTHORIZED)
                    .body(Map.of(
                            "error", "Invalid credentials",
                            "message", ex.getMessage()
                    ));
        } catch (Exception ex) {
            return ResponseEntity.status(HttpServletResponse.SC_INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "error", "Internal server error",
                            "message", ex.getMessage()
                    ));
        }
    }

    @PutMapping("/reset-password")
    public ResponseEntity<?> resetPasswordWithoutToken(@RequestParam String username) {
        boolean userFound = false;
        String generatedPassword;

        // Common password generation logic
        String prefix = "Usr";
        String name = "";
        if (vendorEnquiryRepo.existsByUsername(username)) {
            VendorEnquiry user = vendorEnquiryRepo.findByUsername(username).get();
            name = user.getName().replaceAll("\\s+", "");
            prefix = name.length() >= 3 ? name.substring(0, 3) : name;

            Random random = new Random();
            String randomPart = String.format("%03d", random.nextInt(900) + 100); // 3-digit number
            generatedPassword = prefix + "@" + randomPart;

            user.setPassword(passwordEncoder.encode(generatedPassword));
            vendorEnquiryRepo.save(user);
            emailService.sendVendorEnquiryEmail(user, generatedPassword);

            userFound = true;
        }

        if (adminUserRepository.existsByUsername(username)) {
            AdminUser admin = adminUserRepository.findByUsername(username).get();
            name = admin.getName().replaceAll("\\s+", "");
            prefix = name.length() >= 3 ? name.substring(0, 3) : name;

            Random random = new Random();
            String randomPart = String.format("%03d", random.nextInt(900) + 100);
            generatedPassword = prefix + "@" + randomPart;

            admin.setPassword(passwordEncoder.encode(generatedPassword));
            adminUserRepository.save(admin);
            boolean isSuperDuper = admin.getAuthorities().stream()
                    .anyMatch(auth -> auth.getAuthority().equals("ROLE_SUPER_DUPER_ADMIN"));
                boolean isSuper = admin.getAuthorities().stream()
                    .anyMatch(auth -> auth.getAuthority().equals("ROLE_SUPER_ADMIN"));
            if (isSuperDuper) {
                emailService.sendSuperAdminEmail(admin.getEmail(), admin.getUsername(), generatedPassword);
            } else if (isSuper) {
                emailService.sendLoginCredentials(admin.getEmail(), admin.getUsername(), generatedPassword);
            }

            userFound = true;
        }

        if (!userFound) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found.");
        }

        return ResponseEntity.ok("Password has been reset successfully and sent to the email.");
    }

    
}

