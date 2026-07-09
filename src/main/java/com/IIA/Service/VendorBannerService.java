package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.Vendor;
import com.IIA.Models.VendorBanner;
import com.IIA.Repositories.VendorBannerRepository;
import com.IIA.Repositories.VendorRepository;

@Service
public class VendorBannerService {

	@Autowired
	private VendorBannerRepository vendorBannerRepository;
	
	@Autowired
	private VendorRepository vendorRepository;

	public VendorBanner addBanner(Long vendorId, VendorBanner vendorBanner) {
		Vendor vendor = vendorRepository.findById(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendor onot found"));
		vendorBanner.setVendor(vendor);
		return vendorBannerRepository.save(vendorBanner);
	}

	public VendorBanner getBannerByVendor(Long vendorId) {
		
		return vendorBannerRepository.findByVendorVendorId(vendorId);
	}

	public VendorBanner getBannerById(Long id) {
	
		return vendorBannerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("banner not found"));
	}

	public List<VendorBanner> getAllBanners() {
		return vendorBannerRepository.findAll();
	}

	public VendorBanner editBannerById(Long id, VendorBanner banner) {
		VendorBanner vendorBanner = vendorBannerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("banner not found"));
		
		if(banner.getCompanyBanner()!=null) {
			vendorBanner.setCompanyBanner(banner.getCompanyBanner());
		}
		if(banner.getCompanyLogo()!=null) {
			vendorBanner.setCompanyLogo(banner.getCompanyLogo());
		}
		if(banner.getCompanyName()!=null) {
			vendorBanner.setCompanyName(banner.getCompanyName());
		}
		if(banner.getEstablishedYear()!=null) {
			vendorBanner.setEstablishedYear(banner.getEstablishedYear());
		}
		if(banner.getFacebookImage()!=null) {
			vendorBanner.setFacebookImage(banner.getFacebookImage());
		}
		if(banner.getFacebookLink()!=null) {
			vendorBanner.setFacebookLink(banner.getFacebookLink());
		}
		if(banner.getInstagramImage()!=null) {
			vendorBanner.setInstagramImage(banner.getInstagramImage());
		}
		if(banner.getInstagramLink()!=null) {
			vendorBanner.setInstagramLink(banner.getInstagramLink());
		}
		if(banner.getTwitterImage()!=null) {
			vendorBanner.setTwitterImage(banner.getTwitterImage());
		}
		if(banner.getTwitterLink()!=null) {
			vendorBanner.setTwitterLink(banner.getTwitterLink());
		}
		if(banner.getWhatsappImage()!=null) {
			vendorBanner.setWhatsappImage(banner.getWhatsappImage());
		}
		if(banner.getWhatsappLink()!=null) {
			vendorBanner.setWhatsappLink(banner.getWhatsappLink());
		}
		return vendorBannerRepository.save(vendorBanner);
	}

	public void deleteBanner(Long id) {
		VendorBanner banner = vendorBannerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("id not found"));
		if(banner!=null) {
			vendorBannerRepository.deleteById(id);
		}
		
	}
}
