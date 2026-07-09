package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.AdminUser;
import com.IIA.Models.SuperAdminGallery;
import com.IIA.Repositories.AdminUserRepository;
import com.IIA.Repositories.SuperAdminGalleryRepository;

@Service
public class SuperAdminGalleryService {
	
	@Autowired
	private AdminUserRepository adminUserRepository;
	
	@Autowired
	private SuperAdminGalleryRepository galleryRepository;

	public SuperAdminGallery addGallery(Long adminId, SuperAdminGallery gallery) {
		AdminUser adminUser = adminUserRepository.findById(adminId).orElseThrow(() -> new ResourceNotFoundException("admin not found"));
		gallery.setAdminUser(adminUser);
		return galleryRepository.save(gallery);
	}

	public List<SuperAdminGallery> getAllImages() {
		return galleryRepository.findAll();
	}

	public SuperAdminGallery getImage(Long id) {
		return galleryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("image not found"));
	}

	public SuperAdminGallery editImage(Long id, SuperAdminGallery gallery) {
		SuperAdminGallery adminGallery = galleryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("image not found"));
		if(gallery.getImage()!=null) {
			adminGallery.setImage(gallery.getImage());
		}
		if(gallery.getTittle()!=null) {
			adminGallery.setTittle(gallery.getTittle());
		}
		return galleryRepository.save(adminGallery);
	}

	public void deleteImage(Long id) {
		SuperAdminGallery adminGallery = galleryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("image not found"));
		galleryRepository.delete(adminGallery);	
	}

}
