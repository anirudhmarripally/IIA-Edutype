package com.IIA.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.SuperAdminBilling;
import com.IIA.Repositories.SuperAdminBillingRepository;

@Service
public class SuperAdminBillingService {

	@Autowired
	private SuperAdminBillingRepository billingRepository;

	public SuperAdminBilling addBilling(SuperAdminBilling billing) {
		
		return billingRepository.save(billing);
	}

	public SuperAdminBilling getBilling(Long id) {
		return billingRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("billing not found"));
	}

	public SuperAdminBilling editBilling(Long id, SuperAdminBilling billing) {
		SuperAdminBilling adminBilling = billingRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("billing not found"));
		if(billing.getCommissionCharges()!=null) {
			adminBilling.setCommissionCharges(billing.getCommissionCharges());
		}
		adminBilling.setCommissionChargesVisiblity(billing.isCommissionChargesVisiblity());
		adminBilling.setPlatformChargesVisiblity(billing.isPlatformChargesVisiblity());
		if(billing.getPlatformCharges()!=null) {
			adminBilling.setPlatformCharges(billing.getPlatformCharges());
		}
		return billingRepository.save(adminBilling);
	}
}
