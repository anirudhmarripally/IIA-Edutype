package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.AdminUser;
import com.IIA.Models.SuperAdminBanner;
import com.IIA.Repositories.AdminUserRepository;
import com.IIA.Repositories.SuperAdminBannerRepository;

@Service
public class SuperAdminBannerService {

	@Autowired
	private SuperAdminBannerRepository bannerRepository;
	
	@Autowired
	private AdminUserRepository adminUserRepository;

	public SuperAdminBanner addBanner(Long id, SuperAdminBanner banner) {
		AdminUser adminUser = adminUserRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("admin not found"));
		banner.setAdminUser(adminUser);
		return bannerRepository.save(banner);
	}

	public SuperAdminBanner getBanner(Long id) {
		return bannerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("banner not found"));
	}

	public List<SuperAdminBanner> getAllbanner() {
		return bannerRepository.findAll();
	}

	public SuperAdminBanner editBanner(Long id, SuperAdminBanner banner) {
		SuperAdminBanner adminBanner = bannerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("banner not found"));
		if(banner.getBanner()!=null) {
			adminBanner.setBanner(banner.getBanner());
		}
		if(banner.getCompanyLogo()!=null) {
			adminBanner.setCompanyLogo(banner.getCompanyLogo());
		}
		if(banner.getCompanyName()!=null) {
			adminBanner.setCompanyName(banner.getCompanyName());
		}
		if(banner.getDescription()!=null) {
			adminBanner.setDescription(banner.getDescription());
		}
		if(banner.getImage1()!=null) {
			adminBanner.setImage1(banner.getImage1());
		}
		if(banner.getImage2()!=null) {
			adminBanner.setImage2(banner.getImage2());
		}
		if(banner.getImage3()!=null) {
			adminBanner.setImage3(banner.getImage3());
		}
		if(banner.getImage4()!=null) {
			adminBanner.setImage4(banner.getImage4());
		}
		if(banner.getYear()!=null) {
			adminBanner.setYear(banner.getYear());
		}
		return bannerRepository.save(adminBanner);
	}

	public void deleteBanner(Long id) {
		SuperAdminBanner banner = bannerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("banner not found"));
		if(banner == null) {
			throw new NullPointerException("banner not found");
		}
		bannerRepository.delete(banner);
		
	}
}
