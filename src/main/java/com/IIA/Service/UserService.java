package com.IIA.Service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.User;
import com.IIA.Payloads.UserRegistrationDto;
import com.IIA.Repositories.UserRepository;
import com.IIA.UtilSecurity.EmailService;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private JavaMailSender mailSender; // Only needed if sending real emails

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private EmailService emailService;

	public User register(UserRegistrationDto dto) {
	    User user = new User();
	    user.setEmail(dto.getEmail());
	    user.setName(dto.getName());
	    user.setPhoneNumber(dto.getPhoneNumber());
	    user.setUsername(dto.getUsername());
	    user.setPassword(passwordEncoder.encode(dto.getPassword()));
	    user.setProfileImage(dto.getProfileImage());

	    User savedUser = userRepository.save(user);

	    // Send welcome email
	    String subject = "Welcome to Our Platform";
	    String text = "Hi " + user.getName() + ",\n\nYour account has been created successfully.\n\nThanks!";
	    emailService.sendEmail(user.getEmail(), subject, text);

	    return savedUser;
	}

	public void processForgotPassword(String email) {
		try {
			User user = userRepository.findByEmail(email)
		            .orElseThrow(() -> new ResourceNotFoundException("No user found with email: " + email));
	
		    String token = UUID.randomUUID().toString();
		    user.setResetToken(token);
		    userRepository.save(user);
	
		    SimpleMailMessage mailMessage = new SimpleMailMessage();
			mailMessage.setTo(user.getEmail());
			mailMessage.setSubject("Password Reset Request");
			mailMessage.setText("To reset your password, click the following link: "
					+ "http://localhost:3000/resetpassword?token=" + token);
	
	//            mailMessage.setText("To reset your password, click the following link: " +
	//                    "http://localhost/latest-file/maamaas/email-login.php?token=" + resetToken);
	
			mailSender.send(mailMessage);
		} catch (Exception e) {
			// Log the exception for debugging purposes
			e.printStackTrace();
			throw new RuntimeException("Error processing forgot password request: " + e.getMessage());
		}
	}

	public void resetPassword(String token, String newPassword, String confirmPassword) {
		User user = userRepository.findByResetToken(token).get();
		if (user == null) {
			throw new RuntimeException("Invalid token");
		}

		// Check if the token is expired
		

		// Validate that newPassword and confirmPassword are the same
		if (!newPassword.equals(confirmPassword)) {
			throw new RuntimeException("Passwords do not match");
		}

		String encodedPassword = passwordEncoder.encode(newPassword);
		// Reset password
		user.setPassword(encodedPassword);
		user.setResetToken(null);

		// Save updated user entity
		userRepository.save(user);
		
	}
	
	public Long login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return user.getId();
    }
	public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // READ BY ID
 
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));
    }

    // UPDATE
    
    public User updateUser(Long id, User updatedUser) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));

        if (updatedUser.getName() != null) {
            user.setName(updatedUser.getName());
        }
        if (updatedUser.getEmail() != null) {
            user.setEmail(updatedUser.getEmail());
        }
        if (updatedUser.getPassword() != null) {
            user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
        }
        // Other fields if you have any
        if(updatedUser.getPhoneNumber()!=null) {
        	user.setPhoneNumber(updatedUser.getPhoneNumber());
        }
        if(updatedUser.getProfileImage()!=null) {
        	user.setProfileImage(updatedUser.getProfileImage());
        }
        if(updatedUser.getBio()!=null) {
        	user.setBio(updatedUser.getBio());
        }
        if(updatedUser.getFacebookUrl()!=null) {
        	user.setFacebookUrl(updatedUser.getFacebookUrl());
        }
        if(updatedUser.getInstagramUrl()!=null) {
        	user.setInstagramUrl(updatedUser.getInstagramUrl());
        }
        if(updatedUser.getLinkedInUrl()!=null) {
        	user.setLinkedInUrl(updatedUser.getLinkedInUrl());
        }
        return userRepository.save(user);
    }

    // DELETE

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with ID: " + id);
        }
        userRepository.deleteById(id);
    }
}
