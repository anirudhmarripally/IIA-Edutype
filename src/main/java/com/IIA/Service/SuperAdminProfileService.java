package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.AdminUser;
import com.IIA.Models.SuperAdminProfile;
import com.IIA.Repositories.AdminUserRepository;
import com.IIA.Repositories.SuperAdminProfileRepository;

@Service
public class SuperAdminProfileService {

	@Autowired
	private SuperAdminProfileRepository profileRepository;

	@Autowired
	private AdminUserRepository adminUserRepository;

	public SuperAdminProfile addProfile(Long id, SuperAdminProfile adminProfile) {
		AdminUser adminUser = adminUserRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("admin not found"));
		adminProfile.setAdminUser(adminUser);
		adminProfile.setId(id);
		if (profileRepository.existsBy()) {
            throw new IllegalStateException("Super Admin profile already exists. Only one allowed.");
        }
		return profileRepository.save(adminProfile);
	}

	public SuperAdminProfile getProfileById(Long id) {
		return profileRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("admin not found"));
	}

	public List<SuperAdminProfile> getAllProfiles() {
		return profileRepository.findAll();
	}

	public SuperAdminProfile editProfileById(Long id, SuperAdminProfile adminProfile) {
		SuperAdminProfile profile = profileRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("admin not found"));
		if (adminProfile.getAadharImage() != null) {
			profile.setAadharImage(adminProfile.getAadharImage());
		}
		if (adminProfile.getAadharNumber() != null) {
			profile.setAadharNumber(adminProfile.getAadharNumber());
		}
		if (adminProfile.getAccountNumber() != null) {
			profile.setAccountNumber(adminProfile.getAccountNumber());
		}
		if (adminProfile.getAddressLine() != null) {
			profile.setAddressLine(adminProfile.getAddressLine());
		}
		if (adminProfile.getBankName() != null) {
			profile.setBankName(adminProfile.getBankName());
		}
		if (adminProfile.getBranchName() != null) {
			profile.setBranchName(adminProfile.getBranchName());
		}
		if (adminProfile.getCinNumber() != null) {
			profile.setCinNumber(adminProfile.getCinNumber());
		}
		if (adminProfile.getCity() != null) {
			profile.setCity(adminProfile.getCity());
		}
		if (adminProfile.getCompanyName() != null) {
			profile.setCompanyName(adminProfile.getCompanyName());
		}
		if (adminProfile.getDistrict() != null) {
			profile.setDistrict(adminProfile.getDistrict());
		}
		if (adminProfile.getDoorNumber() != null) {
			profile.setDoorNumber(adminProfile.getDoorNumber());
		}
		if (adminProfile.getEmail() != null) {
			profile.setEmail(adminProfile.getEmail());
		}
		if (adminProfile.getGstNumber() != null) {
			profile.setGstNumber(adminProfile.getGstNumber());
		}
		if (adminProfile.getHolderName() != null) {
			profile.setHolderName(adminProfile.getHolderName());
		}
		if (adminProfile.getIfscCode() != null) {
			profile.setIfscCode(adminProfile.getIfscCode());
		}
		if (adminProfile.getLandMark() != null) {
			profile.setLandMark(adminProfile.getLandMark());
		}
		if (adminProfile.getLocation() != null) {
			profile.setLocation(adminProfile.getLocation());
		}
		if (adminProfile.getOwnerName() != null) {
			profile.setOwnerName(adminProfile.getOwnerName());
		}
		if (adminProfile.getPanImage() != null) {
			profile.setPanImage(adminProfile.getPanImage());
		}
		if (adminProfile.getPanNumber() != null) {
			profile.setPanNumber(adminProfile.getPanNumber());
		}
		if (adminProfile.getPhoneNumber() != null) {
			profile.setPhoneNumber(adminProfile.getPhoneNumber());
		}
		if (adminProfile.getPincode() != null) {
			profile.setPincode(adminProfile.getPincode());
		}
		if (adminProfile.getState() != null) {
			profile.setState(adminProfile.getState());
		}
		if (adminProfile.getStateCode() != null) {
			profile.setStateCode(adminProfile.getStateCode());
		}
		if (adminProfile.getTradeEndDate() != null) {
			profile.setTradeEndDate(adminProfile.getTradeEndDate());
		}
		if (adminProfile.getTradeLicenseDocument() != null) {
			profile.setTradeLicenseDocument(adminProfile.getTradeLicenseDocument());
		}
		if (adminProfile.getTradeLicenseNumber() != null) {
			profile.setTradeLicenseNumber(adminProfile.getTradeLicenseNumber());
		}
		if (adminProfile.getTradeStartDate() != null) {
			profile.setTradeStartDate(adminProfile.getTradeStartDate());
		}
		return profileRepository.save(profile);
	}

	public void deleteProfile(Long id) {
		SuperAdminProfile adminProfile = profileRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("admin not found"));
		if(adminProfile==null) {
			throw new NullPointerException("admin not found");
		}
		profileRepository.delete(adminProfile);
		
	}
}
