package com.IIA.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.EnumCollections.Approval;
import com.IIA.Helper.EnumCollections.PaymentStatus;
import com.IIA.Helper.EnumCollections.SubscriptionStatus;
import com.IIA.Models.Payment;
import com.IIA.Models.SubscriptionPlan;
import com.IIA.Models.VendorEnquiry;
import com.IIA.Models.VendorSubscription;
import com.IIA.Payloads.PaymentRequest;
import com.IIA.Repositories.PaymentRespository;
import com.IIA.Repositories.SubscriptionPlanRepository;
import com.IIA.Repositories.VendorEnquiryRepository;
import com.IIA.Repositories.VendorSubscriptionRepository;

import jakarta.transaction.Transactional;

@Service
public class PaymentService {

    @Autowired
    private PaymentRespository paymentRepository;
    
    @Autowired
    private VendorEnquiryRepository vendorEnquiryRepo;
    
    @Autowired
    private SubscriptionPlanRepository subscriptionPlanRepository;
    
    @Autowired
    private VendorSubscriptionRepository vendorSubscriptionRepo;

    // Retrieve all payments
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // Retrieve payment by id
    @Transactional
    public Payment getPaymentById(Long id) {
        return paymentRepository.findFullPaymentById(id)
            .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    public Payment createPayment(PaymentRequest request) {
        VendorEnquiry vendorEnquiry = vendorEnquiryRepo.findById(request.getVendorId())
                .orElseThrow(() -> new RuntimeException("Vendor not found"));
        SubscriptionPlan plan = subscriptionPlanRepository.findById(request.getSubscriptionPlanId())
                .orElseThrow(() -> new RuntimeException("Subscription Plan not found"));
        Payment payment = new Payment();
        payment.setVendorEnquiry(vendorEnquiry);
        payment.setSubscriptionPlan(plan);
        payment.setAmount(plan.getPrice());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setStatus(PaymentStatus.PAID); // Set based on business logic
        payment.setTransactionId(request.getTransactionId());
        payment.setApproval(Approval.PENDING);
        return paymentRepository.save(payment);
    }


    // Update an existing payment
    @Transactional
    public Payment updatePayment(Long id, Payment paymentDetails) {
        return paymentRepository.findFullPaymentById(id).map(payment -> {

            if (paymentDetails.getVendorEnquiry() != null)
                payment.setVendorEnquiry(paymentDetails.getVendorEnquiry());

            if (paymentDetails.getSubscriptionPlan() != null)
                payment.setSubscriptionPlan(paymentDetails.getSubscriptionPlan());

            if (paymentDetails.getAmount() != null)
                payment.setAmount(paymentDetails.getAmount());

            if (paymentDetails.getPaymentDate() != null)
                payment.setPaymentDate(paymentDetails.getPaymentDate());

            if (paymentDetails.getStatus() != null)
                payment.setStatus(paymentDetails.getStatus());

            if (paymentDetails.getTransactionId() != null)
                payment.setTransactionId(paymentDetails.getTransactionId());

            if (paymentDetails.getApproval() != null)
                payment.setApproval(paymentDetails.getApproval());

            Payment updatedPayment = paymentRepository.save(payment);

            // ✅ Create vendor subscription if not exists
            if (updatedPayment.getStatus() == PaymentStatus.PAID &&
                updatedPayment.getApproval() == Approval.APPROVED) {

                boolean alreadyExists = vendorSubscriptionRepo
                    .existsByPayment_Id(updatedPayment.getId());

                if (!alreadyExists) {
                    if (updatedPayment.getVendorEnquiry() == null ||
                        updatedPayment.getSubscriptionPlan() == null) {
                        throw new IllegalStateException("Vendor or Plan is null for payment ID: " + updatedPayment.getId());
                    }

                    VendorSubscription sub = new VendorSubscription();
                    sub.setVendorEnquiry(updatedPayment.getVendorEnquiry());
                    sub.setSubscriptionPlan(updatedPayment.getSubscriptionPlan());
                    sub.setPayment(updatedPayment);

                    LocalDateTime start = LocalDateTime.now();
                    LocalDateTime end = start.plusDays(updatedPayment.getSubscriptionPlan().getDays());

                    sub.setStartDate(start);
                    sub.setEndDate(end);
                    sub.setStatus(SubscriptionStatus.ACTIVE);

                    vendorSubscriptionRepo.save(sub);
                }
            }

            return updatedPayment;

        }).orElseThrow(() -> new RuntimeException("Payment not found with id " + id));
    }




//    @Transactional
//    public Payment updatePayment(Long id, Payment paymentDetails) {
//        return paymentRepository.findFullPaymentById(id).map(payment -> {
//
//            if (paymentDetails.getVendorEnquiry() != null) {
//                payment.setVendorEnquiry(paymentDetails.getVendorEnquiry());
//            }
//            if (paymentDetails.getSubscriptionPlan() != null) {
//                payment.setSubscriptionPlan(paymentDetails.getSubscriptionPlan());
//            }
//            if (paymentDetails.getAmount() != null) {
//                payment.setAmount(paymentDetails.getAmount());
//            }
//            if (paymentDetails.getPaymentDate() != null) {
//                payment.setPaymentDate(paymentDetails.getPaymentDate());
//            }
//            if (paymentDetails.getStatus() != null) {
//                payment.setStatus(paymentDetails.getStatus());
//            }
//            if (paymentDetails.getTransactionId() != null) {
//                payment.setTransactionId(paymentDetails.getTransactionId());
//            }
//            if (paymentDetails.getApproval() != null) {
//                payment.setApproval(paymentDetails.getApproval());
//            }
//
//            return paymentRepository.save(payment);
//
//        }).orElseThrow(() -> new RuntimeException("Payment not found with id " + id));
//    }



    // Delete a payment by id
    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }
    
    public List<PaymentRequest> getAllTotalPayment() {
    	return paymentRepository.findAll().stream()
                .map(payment -> new PaymentRequest(
                    payment.getId(),
                    payment.getAmount(),
                    payment.getSubscriptionPlan().getId(), 
                    payment.getSubscriptionPlan().getPlanType(),
                    payment.getVendorEnquiry().getVendorId(), 
                    payment.getVendorEnquiry().getName(),
                    payment.getVendorEnquiry().getCity(),
//                    payment.getVendorEnquiry().getBusinessVertical(),
                    payment.getVendorEnquiry().getEmail(),
                    payment.getVendorEnquiry().getMobileNumber(),
                    payment.getVendorEnquiry().getUsername(),
                    payment.getTransactionId(),
                    payment.getStatus(),
                    payment.getApproval()
            ))
            .collect(Collectors.toList());
    }


}
