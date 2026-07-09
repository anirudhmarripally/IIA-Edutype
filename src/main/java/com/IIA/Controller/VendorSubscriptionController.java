package com.IIA.Controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Helper.EnumCollections.SubscriptionStatus;
import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.Payment;
import com.IIA.Models.SubscriptionPlan;
import com.IIA.Models.VendorEnquiry;
import com.IIA.Models.VendorSubscription;
import com.IIA.Payloads.SubscriptionRequest;
import com.IIA.Repositories.PaymentRespository;
import com.IIA.Repositories.SubscriptionPlanRepository;
import com.IIA.Repositories.VendorEnquiryRepository;
import com.IIA.Repositories.VendorSubscriptionRepository;
import com.IIA.Service.VendorSubscriptionService;

@CrossOrigin
@RestController
@RequestMapping("/subscriptions")
public class VendorSubscriptionController {

    @Autowired
    private VendorSubscriptionService vendorSubscriptionService;
    
    @Autowired
    private VendorEnquiryRepository vendorEnquiryRepo;
    
    @Autowired
    private SubscriptionPlanRepository subscriptionPlanRepository;

    @Autowired
    private VendorSubscriptionRepository vendorSubscriptionRepo;
    
    @Autowired
    private PaymentRespository paymentRespository;

    // Create a new subscription
    @PostMapping("/subscribe")
    public ResponseEntity<VendorSubscription> createSubscription(@RequestBody SubscriptionRequest request) {
        VendorSubscription subscription = vendorSubscriptionService.createUserSubscription(
                request.getVendorId(), request.getSubscriptionPlanId(), request.getPaymentId()
        );
        return ResponseEntity.ok(subscription);
    }

    // Get user subscription by user ID
    @GetMapping("/user/{vendorId}")
    public ResponseEntity<VendorSubscription> getUserSubscription(@PathVariable Long vendorId) {
    	VendorSubscription subscription = vendorSubscriptionService.getUserSubscriptionById(vendorId);
        return ResponseEntity.ok(subscription);
    }

    // Check if a user's subscription is expired
    @GetMapping("/vendor/{vendorId}/expired")
    public ResponseEntity<Boolean> isSubscriptionExpired(@PathVariable Long vendorId) {
        boolean isExpired = vendorSubscriptionService.isSubscriptionActive(vendorId);
        return ResponseEntity.ok(isExpired);
    }
    
    @PostMapping("/renew")
    public ResponseEntity<?> renewSubscription(@RequestParam Long vendorId, @RequestParam Long planId,@RequestParam Long paymentId) {
        VendorEnquiry vendorEnquiry = vendorEnquiryRepo.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("vendor not found"));

        SubscriptionPlan plan = subscriptionPlanRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found"));
        
        Payment payment = paymentRespository.findById(paymentId).orElseThrow(() -> new RuntimeException("payment not found"));

        VendorSubscription subscription = vendorEnquiry.getVendorSubscription();
        if (subscription == null) {
            subscription = new VendorSubscription();
            subscription.setVendorEnquiry(vendorEnquiry);
            subscription.setPayment(payment);
        }

        subscription.setStartDate(LocalDateTime.now());
        subscription.setEndDate(LocalDateTime.now().plusDays(plan.getDays()));

        vendorSubscriptionRepo.save(subscription);
        return ResponseEntity.ok("Subscription renewed successfully.");
    }
    @GetMapping("/getsubscriptions/{vendorId}")
    public ResponseEntity<?> getSubscriptionByVendorId(@PathVariable Long vendorId){
        VendorSubscription subscription = vendorSubscriptionService.getVendorSubscriptionByVendorId(vendorId);
        return ResponseEntity.ok(subscription);
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllVendorsSubscription(){
    	List<VendorSubscription> vendor = vendorSubscriptionService.getAllVendorsSubscription();
    	return ResponseEntity.ok(vendor);
    }
    @PutMapping("/vendor/{vendorId}/pause-subscription")
    public ResponseEntity<?> pauseSubscription(@PathVariable Long vendorId) {
    	Optional<VendorSubscription> optional = vendorSubscriptionRepo
    		    .findTopByVendorEnquiryVendorIdOrderByStartDateDesc(vendorId);  // use the correct method

    		if (optional.isEmpty()) {
    		    throw new ResourceNotFoundException("No active subscription found for vendor");
    		}

    		VendorSubscription subscription = optional.get();
    		subscription.setPausedOn(LocalDate.now());
    		subscription.setStatus(SubscriptionStatus.PAUSED);

    		long remainingDays = ChronoUnit.DAYS.between(LocalDate.now(), subscription.getEndDate());
    		subscription.setRemainingDays(remainingDays);

    		vendorSubscriptionRepo.save(subscription);
            return ResponseEntity.ok("Subscription paused successfully");
        
//        return ResponseEntity.badRequest().body("No active subscription found");
    }
    @PutMapping("/vendor/{vendorId}/resume-subscription")
    public ResponseEntity<?> resumeSubscription(@PathVariable Long vendorId) {
        VendorSubscription subscription = vendorSubscriptionRepo.findByVendorEnquiryVendorId(vendorId);

        if (subscription != null && subscription.getStatus() == SubscriptionStatus.PAUSED) {
            subscription.setStatus(SubscriptionStatus.ACTIVE);
            subscription.setResumedOn(LocalDate.now());

            // Optional: Extend endDate by paused duration
            long pausedDays = ChronoUnit.DAYS.between(subscription.getPausedOn(), LocalDate.now());
            subscription.setEndDate(subscription.getEndDate().plusDays(pausedDays));

            vendorSubscriptionRepo.save(subscription);
            return ResponseEntity.ok("Subscription resumed successfully");
        }

        return ResponseEntity.badRequest().body("No paused subscription found");
    }

}

