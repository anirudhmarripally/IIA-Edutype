package com.IIA.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.Vendor;
import com.IIA.Models.VendorEnquiry;
import com.IIA.Repositories.VendorEnquiryRepository;
import com.IIA.Repositories.VendorRepository;

@Service
public class VendorService {
	
	@Autowired
	VendorRepository vendorRepository;

	@Autowired
	VendorEnquiryRepository vendorEnquiryRepository;
	public Vendor addVendor(Long vendorId, Vendor vendor) {
		VendorEnquiry vendorEnquiry = vendorEnquiryRepository.findById(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendorId not found"));
		vendor.setVendorId(vendorId);
		vendor.setUserName(vendorEnquiry.getUsername());
		vendor.setPassword(vendorEnquiry.getPassword());
		vendor.setBio(vendorEnquiry.getBio());
		vendor.setAreas(vendorEnquiry.getAreas());
		vendor.setDescription(vendorEnquiry.getDescription());
		vendor.setSpeakerExperience(vendorEnquiry.getSpeakerExperience());
		vendor.setLinkedIn(vendorEnquiry.getLinkedIn());
		vendor.setProfessionalTittle(vendorEnquiry.getProfessionalTittle());
		vendor.setCompany(vendorEnquiry.getCompany());
		vendor.setFormat(vendorEnquiry.getFormat());
		vendor.setIndustryType(vendorEnquiry.getIndustryType());
		return vendorRepository.save(vendor);
	}
	public Vendor getVendorById(Long vendorId) {
		Vendor vendor = vendorRepository.findById(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendorId not found"));
		return vendor;
	}

	public List<Vendor> getAllVendors() {
		
		return vendorRepository.findAll();
	}

	public void deleteVendorById(Long vendorId) {
		Vendor vendor = vendorRepository.findById(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendorId not found"));
		vendorRepository.delete(vendor);
    }

	public Vendor editVendorById(Long vendorId, Vendor updatedVendor) {
		Vendor existing = vendorRepository.findById(vendorId).orElseThrow(() -> new ResourceNotFoundException("vendorId not found"));
        existing.setHolderName(updatedVendor.getHolderName());
	       existing.setAccountNumber(updatedVendor.getAccountNumber());
	       existing.setBranchName(updatedVendor.getBranchName());
	       existing.setPassbook(updatedVendor.getPassbook());
	       existing.setIfscCode(updatedVendor.getIfscCode());
	       existing.setLocation(updatedVendor.getLocation());
	       existing.setAddressLine(updatedVendor.getAddressLine());
	       existing.setCity(updatedVendor.getCity());
	       existing.setDoorNumber(updatedVendor.getDoorNumber());
	       existing.setLandMark(updatedVendor.getLandMark());
	       existing.setState(updatedVendor.getState());
	       existing.setPincode(updatedVendor.getPincode());
	       existing.setType(updatedVendor.getType());
//	       existing.setBusinessVertical(updatedVendor.getBusinessVertical());
	       existing.setRegisteredName(updatedVendor.getRegisteredName());
	       existing.setRegisteredNameStatus(updatedVendor.isRegisteredNameStatus());
	       existing.setBusinessPlan(updatedVendor.getBusinessPlan());
	       existing.setBusinessPlanStatus(updatedVendor.isBusinessPlanStatus());
	       existing.setType(updatedVendor.getType());
	       existing.setTypeStatus(updatedVendor.isTypeStatus());
	       existing.setOwnerName(updatedVendor.getOwnerName());
	       existing.setOwnerNameStatus(updatedVendor.isOwnerNameStatus());
	       existing.setMobileNumber(updatedVendor.getMobileNumber());
	       existing.setMobileNumberStatus(updatedVendor.isMobileNumberStatus());
	       existing.setEmail(updatedVendor.getEmail());
	       existing.setEmailStatus(updatedVendor.isEmailStatus());
	       existing.setAadharPhotoBack(updatedVendor.getAadharPhotoBack());
	       existing.setAadharPhotoFront(updatedVendor.getAadharPhotoFront());
	       existing.setAadharNumber(updatedVendor.getAadharNumber());
	       existing.setAadharNumberStatus(updatedVendor.getAadharNumberStatus());
	       existing.setPanCardNumber(updatedVendor.getPanCardNumber());
	       existing.setPanCard(updatedVendor.getPanCard());
	       existing.setPanCardStatus(updatedVendor.isPanCardStatus());
	       existing.setWebsiteName(updatedVendor.getWebsiteName());
	       existing.setGstNumber(updatedVendor.getGstNumber());
	       existing.setGstNumberStatus(updatedVendor.isGstNumberStatus());
	       existing.setRegisteredDocumentsBack(updatedVendor.getRegisteredDocumentsBack());
	       existing.setRegisteredDocumentsFront(updatedVendor.getRegisteredDocumentsFront());
//	        existing.setRegisteredDocuments(updatedVendor.getRegisteredDocuments());
	       existing.setRegisteredDocumentsStatus(updatedVendor.isRegisteredDocumentsStatus());
	       existing.setTradeLicense(updatedVendor.getTradeLicense());
	       existing.setTradeLicenseStatus(updatedVendor.isTradeLicenseStatus());
	       existing.setTradeLicenseStartDate(updatedVendor.getTradeLicenseStartDate());
	       existing.setTradeLicenseEndDate(updatedVendor.getTradeLicenseEndDate());
	       existing.setFssaiLicense(updatedVendor.getFssaiLicense());
	       existing.setFssaiLicenseStatus(updatedVendor.isFssaiLicenseStatus());
	       existing.setFssaiStartDate(updatedVendor.getFssaiStartDate());
	       existing.setFssaiEndDate(updatedVendor.getFssaiEndDate());
	       existing.setLabourLicense(updatedVendor.getLabourLicense());
	       existing.setLabourLicenseStatus(updatedVendor.isLabourLicenseStatus());
	       existing.setLabourStartDate(updatedVendor.getLabourStartDate());
	       existing.setLabourEndDate(updatedVendor.getLabourEndDate());
	       existing.setRemarks(updatedVendor.getRemarks());
	       existing.setBlankCheque(updatedVendor.getBlankCheque());
	       return vendorRepository.save(existing);
	
	}
}
