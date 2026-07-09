package com.IIA.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.EnumCollections.Approval;
import com.IIA.Helper.EnumCollections.PaymentStatus;
import com.IIA.Models.Payment;
import com.IIA.Models.SubscriptionPlan;
import com.IIA.Models.VendorEnquiry;
import com.IIA.Models.VendorSubscription;
import com.IIA.Repositories.PaymentRespository;
import com.IIA.Repositories.SubscriptionPlanRepository;
import com.IIA.Repositories.VendorEnquiryRepository;
import com.IIA.Repositories.VendorSubscriptionRepository;

import jakarta.transaction.Transactional;

@Service
public class VendorSubscriptionService {

    @Autowired
    private VendorSubscriptionRepository vendorSubscriptionRepo;

    @Autowired
    private VendorEnquiryRepository vendorEnquiryRepo;

    @Autowired
    private SubscriptionPlanRepository subscriptionPlanRepository;

    @Autowired
    private PaymentRespository paymentRepository;

  
    public VendorSubscription createUserSubscription(Long vendorId, Long planId, Long paymentId) {
        VendorEnquiry vendorEnquiry = vendorEnquiryRepo.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        SubscriptionPlan subscriptionPlan = subscriptionPlanRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("Subscription Plan not found"));

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (payment.getStatus() != PaymentStatus.PAID ) {
            throw new RuntimeException("Subscription cannot be created without a successful payment");
        }
        if(payment.getApproval() != Approval.APPROVED) {
        	throw new RuntimeException("Approval pending");
        }

        VendorSubscription subscription = new VendorSubscription();
        subscription.setVendorEnquiry(vendorEnquiry);
        subscription.setSubscriptionPlan(subscriptionPlan);
        subscription.setPayment(payment);

       
        LocalDateTime startDate = LocalDateTime.now();
        LocalDateTime endDate = startDate.plusDays(subscriptionPlan.getDays());
        subscription.setStartDate(startDate);
        subscription.setEndDate(endDate);

        return vendorSubscriptionRepo.save(subscription);
    }

 
    public VendorSubscription getUserSubscriptionById(Long id) {
        return vendorSubscriptionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User Subscription not found"));
    }

 
    public VendorSubscription updateUserSubscription(Long id, VendorSubscription subscriptionDetails) {
        return vendorSubscriptionRepo.findById(id).map(subscription -> {
            subscription.setVendorEnquiry(subscriptionDetails.getVendorEnquiry());
            subscription.setSubscriptionPlan(subscriptionDetails.getSubscriptionPlan());
            subscription.setPayment(subscriptionDetails.getPayment());

            // If payment is successful and subscription has not started, update dates
            if (subscription.getStartDate() == null &&
                    subscription.getPayment() != null &&
                    subscription.getPayment().getStatus() == PaymentStatus.PAID) {
                LocalDateTime startDate = LocalDateTime.now();
                subscription.setStartDate(startDate);
                subscription.setEndDate(startDate.plusDays(subscription.getSubscriptionPlan().getDays()));
            }

            return vendorSubscriptionRepo.save(subscription);
        }).orElseThrow(() -> new RuntimeException("Subscription not found with id " + id));
    }

 
    public void deleteUserSubscription(Long id) {
        if (!vendorSubscriptionRepo.existsById(id)) {
            throw new RuntimeException("User Subscription not found");
        }
        vendorSubscriptionRepo.deleteById(id);
    }

      public boolean isSubscriptionActive(Long vendorId) {
        return vendorSubscriptionRepo.findTopByVendorEnquiry_VendorIdOrderByEndDateDesc(vendorId)
               .map(subscription -> subscription.getEndDate().isAfter(LocalDateTime.now()))
                .orElse(false);  // Return false if no subscription exists
    }
      @Transactional
      public VendorSubscription getVendorSubscriptionByVendorId(Long vendorId) {
          return vendorSubscriptionRepo.findFullSubscriptionByVendorId(vendorId)
              .orElseThrow(() -> new RuntimeException("Vendor subscription not found"));
      }
      public List<VendorSubscription> getAllVendorsSubscription() {
    	    return vendorSubscriptionRepo.findAllWithFullDetails();
    	}
}
