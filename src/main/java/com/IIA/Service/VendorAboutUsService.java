package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.Vendor;
import com.IIA.Models.VendorAboutUs;
import com.IIA.Repositories.VendorAboutUsRepository;
import com.IIA.Repositories.VendorRepository;

@Service
public class VendorAboutUsService {
	
	@Autowired
	private VendorAboutUsRepository aboutUsRepository;
	
	@Autowired
	private VendorRepository vendorRepository;

	public VendorAboutUs addAboutUs(Long vendorId, VendorAboutUs vendorAboutUs) {
		Vendor vendor = vendorRepository.findById(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendor not found"));
		vendorAboutUs.setVendor(vendor);
		return aboutUsRepository.save(vendorAboutUs);
	}

	public VendorAboutUs getAboutUsByVendor(Long vendorId) {
		return aboutUsRepository.findByVendorVendorId(vendorId);
	}

	public VendorAboutUs getAboutUsById(Long id) {
		return aboutUsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found"));
	}

	public List<VendorAboutUs> getAllAboutUs() {
		return aboutUsRepository.findAll();
	}

	public VendorAboutUs editAboutUsById(Long id, VendorAboutUs aboutUs) {
		VendorAboutUs vendorAboutUs = aboutUsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found"));
		if(aboutUs.getAboutUs()!=null) {
			vendorAboutUs.setAboutUs(aboutUs.getAboutUs());
		}
		if(aboutUs.getImage()!=null) {
			vendorAboutUs.setImage(aboutUs.getImage());
		}
		if(aboutUs.getImage1()!=null) {
			vendorAboutUs.setImage1(aboutUs.getImage1());
		}
		if(aboutUs.getImage2()!=null) {
			vendorAboutUs.setImage2(aboutUs.getImage2());
		}
		if(aboutUs.getImage3()!=null) {
			vendorAboutUs.setImage3(aboutUs.getImage3());
		}
		if(aboutUs.getImage4()!=null) {
			vendorAboutUs.setImage4(aboutUs.getImage4());
		}
		if(aboutUs.getMission()!=null) {
			vendorAboutUs.setMission(aboutUs.getMission());
		}
		if(aboutUs.getVision()!=null) {
			vendorAboutUs.setVision(aboutUs.getVision());
		}
		return aboutUsRepository.save(vendorAboutUs);
	}

	public void deleteAboutUs(Long id) {
		VendorAboutUs aboutUs = aboutUsRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found"));
		if(aboutUs!=null) {
			aboutUsRepository.deleteById(id);
		}
	}
}
