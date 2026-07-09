package com.IIA.Service;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.AdminUser;
import com.IIA.Repositories.AdminUserRepository;
import com.IIA.UtilSecurity.EmailService;



@Service
public class AdminUserService {
	@Autowired
    private AdminUserRepository adminUserRepository;
    
    @Autowired
    private EmailService emailService;
    
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    
    public AdminUser saveAdmin(AdminUser adminUser) {
        adminUser.setEnabled(true);
        adminUser = adminUserRepository.save(adminUser); // 🔁 Save first to get ID

        String name = adminUser.getName().replaceAll("\\s+", "");
        String prefix = name.length() >= 3 ? name.substring(0, 3) : name;
        String paddedId = String.format("%04d", adminUser.getId());

        String generatedUsername = prefix + paddedId + 'a';
        Random random = new Random();
        String rawPassword = prefix + "@" + (random.nextInt(10)) + (random.nextInt(10)) + (random.nextInt(10));

        adminUser.setUsername(generatedUsername);
        adminUser.setPassword(passwordEncoder.encode(rawPassword));

        // Send email based on role
        boolean isSuperDuper = adminUser.getAuthorities().stream()
            .anyMatch(auth -> auth.getAuthority().equals("ROLE_SUPER_DUPER_ADMIN"));
        boolean isSuper = adminUser.getAuthorities().stream()
            .anyMatch(auth -> auth.getAuthority().equals("ROLE_SUPER_ADMIN"));

        if (isSuperDuper) {
            emailService.sendSuperAdminEmail(adminUser.getEmail(), generatedUsername, rawPassword);
        } else if (isSuper) {
            emailService.sendLoginCredentials(adminUser.getEmail(), generatedUsername, rawPassword);
        }

        return adminUserRepository.save(adminUser); // 🔁 Save again with updated username/password
    }



    
    public List<AdminUser> getAllAdmins() {
        return adminUserRepository.findAll();
    }

    public Optional<AdminUser> getAdminById(Long id) {
        return adminUserRepository.findById(id);
    }



	
	public AdminUser updateAdmin(Long id, AdminUser adminUser) {
		AdminUser user = adminUserRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found"));
		
		
		if(adminUser.getEmail()!=null) {
			user.setEmail(adminUser.getEmail());
		}
		
		if(adminUser.getName()!=null) {
			user.setName(adminUser.getName());
		}
		if(adminUser.getPhoneNumber()!=null) {
			user.setPhoneNumber(adminUser.getPhoneNumber());
		}
		if(adminUser.getBusinessModules()!=null) {
			user.setBusinessModules(adminUser.getBusinessModules());
		}
		return adminUserRepository.save(user);
	}




	public void deleteAdminById(Long id) {
		AdminUser admin = adminUserRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found"));
		
		 adminUserRepository.deleteById(id);
		
	}
}
