package com.IIA.UtilSecurity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.IIA.Models.VendorEnquiry;

import jakarta.activation.DataSource;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.util.ByteArrayDataSource;



@Service
public class EmailService {


 
    @Autowired
    private JavaMailSender mailSender;
    
    
    private final String adminEmail = "maamaashouses@gmail.com";
    
    public void sendEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }

    public void sendVendorEnquiryEmail(VendorEnquiry enquiry,String generatedPassword) {
        // 1) Email to the vendor
        try {
            SimpleMailMessage vendorMsg = new SimpleMailMessage();
            vendorMsg.setTo(enquiry.getEmail());
            vendorMsg.setSubject("Vendor Enquiry Confirmation");
            String vendorBody = String.format(
                "Dear %s,\n\nThank you for your enquiry.\n\n"
                + "Here are your account details:\n"
                + "Username: %s\n"
                + "Password: %s\n\n"
               
                + "City: %s\n"
                + "Mobile: %s\n\n"
                + "We will reach out to you shortly.\n\n"
                + "Best Regards,\nAdmin Team",
                enquiry.getName(),
                enquiry.getUsername(),
                generatedPassword,
                
                enquiry.getCity(),
                enquiry.getMobileNumber()
            );
            vendorMsg.setText(vendorBody);
            mailSender.send(vendorMsg);
        } catch (Exception ex) {
            // log vendor-mail failure
            ex.printStackTrace();
        }

        // 2) Email to the admin
        try {
            SimpleMailMessage adminMsg = new SimpleMailMessage();
            adminMsg.setTo(adminEmail);
            adminMsg.setSubject("New Vendor Enquiry Received");
            String adminBody = String.format(
                "Hello Admin,\n\nA new vendor enquiry has been submitted:\n\n"
                + "ID: %d\n"
                + "Name: %s\n"
                + "Email: %s\n"
                + "Mobile: %s\n"
                + "City: %s\n"
                + "Assigned Username: %s\n"
                + "Assigned Password: %s\n\n"
                + "Please follow up as needed.\n\nRegards,\nYour Application",
                enquiry.getVendorId(),
                enquiry.getName(),
                enquiry.getEmail(),
                enquiry.getMobileNumber(),
                enquiry.getCity(),
                
                enquiry.getUsername(),
                generatedPassword
            );
            adminMsg.setText(adminBody);
            mailSender.send(adminMsg);
        } catch (Exception ex) {
            // log admin-mail failure
            ex.printStackTrace();
        }
    }

    public void sendLoginCredentials(String to, String username, String password) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Your Employee Login Credentials");
        message.setText("Dear Employee,\n\nYour account has been created.\n\n"
                + "Username: " + username + "\n"
                + "Password: " + password + "\n\n"
                + "Please keep this information safe.\n\nRegards,\nAdmin Team");

        mailSender.send(message);
    }

	public void sendSuperAdminEmail(String email, String generatedUsername, String rawPassword) {
		SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Your Super Admin Login Credentials");
        message.setText("Dear Admin,\n\nYour account has been created.\n\n"
                + "Username: " + generatedUsername + "\n"
                + "Password: " + rawPassword + "\n\n"
                + "Please keep this information safe.\n\nRegards,\nTechnical Team");

        mailSender.send(message);
		
	}
	 public void sendUserEnquiryToSuperAdmin(String subject, String text) {
	       sendEmail(adminEmail, subject, text);
	   }
//	 public void sendEmailWithAttachment(
//	            String to,
//	            String subject,
//	            String body,
//	            byte[] attachment,
//	            String fileName
//	    ) {
//	        // Implement using JavaMailSender or other email service
//	        // Example: MimeMessageHelper with ByteArrayDataSource
//		 try {
//		 	MimeMessage message = mailSender.createMimeMessage();
//	        MimeMessageHelper helper = new MimeMessageHelper(message, true);
//
//	        helper.setTo(to);
//	        helper.setSubject(subject);
//	        helper.setText(body);
//
//	        // Attach PDF
//	        DataSource dataSource = new ByteArrayDataSource(attachment, "application/pdf");
//	        helper.addAttachment(fileName, dataSource);
//	    } catch (Exception e) {
//	        throw new RuntimeException("Failed to send email to " + to, e);
//	    }
//	 }
	 public void sendEmailWithAttachment(String to, String subject, String text, byte[] attachmentData, String fileName) {
		    try {
		        MimeMessage message = mailSender.createMimeMessage();
		        MimeMessageHelper helper = new MimeMessageHelper(message, true);

		        helper.setTo(to);
		        helper.setSubject(subject);
		        helper.setText(text);

		        // Attach PDF
		        DataSource dataSource = new ByteArrayDataSource(attachmentData, "application/pdf");
		        helper.addAttachment(fileName, dataSource);

		        mailSender.send(message);
		    } catch (Exception e) {
		        throw new RuntimeException("Failed to send email to " + to, e);
		    }
		}
    
    
}