package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.AdminUser;
import com.IIA.Models.SuperAdminAboutUs;
import com.IIA.Repositories.AdminUserRepository;
import com.IIA.Repositories.SuperAdminAboutUsRepository;

@Service
public class SuperAdminAboutUsService {
	
	@Autowired
	private SuperAdminAboutUsRepository aboutUsRepository;
	
	@Autowired
	private AdminUserRepository adminUserRepository;

	public SuperAdminAboutUs addAboutUs(Long adminId, SuperAdminAboutUs aboutUs) {
		AdminUser admin = adminUserRepository.findById(adminId)
				.orElseThrow(() -> new RuntimeException("Admin not found with ID: " + adminId));
		aboutUs.setAdminUser(admin);
		return aboutUsRepository.save(aboutUs);
	}

	public SuperAdminAboutUs getAboutUs(Long id) {
		return aboutUsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("aboutUs not found"));
	}

	public List<SuperAdminAboutUs> getAllAboutUs() {
		// TODO Auto-generated method stub
		return aboutUsRepository.findAll();
	}

	public SuperAdminAboutUs editAboutUs(Long id, SuperAdminAboutUs aboutUs) {
		SuperAdminAboutUs us = aboutUsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("aboutUs not found"));
		if(aboutUs.getAboutUsImage()!=null) {
			us.setAboutUsImage(aboutUs.getAboutUsImage());
		}
		if(aboutUs.getAboutUsText()!=null) {
			us.setAboutUsText(aboutUs.getAboutUsText());
		}
		if(aboutUs.getMission()!=null) {
			us.setMission(aboutUs.getMission());
		}
		if(aboutUs.getVision()!=null) {
			us.setVision(aboutUs.getVision());
		}
		return aboutUsRepository.save(us);
	}

	public void deleteAboutUs(Long id) {
		SuperAdminAboutUs aboutUs = aboutUsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("about us not found"));
		aboutUsRepository.delete(aboutUs);
		
	}

}
