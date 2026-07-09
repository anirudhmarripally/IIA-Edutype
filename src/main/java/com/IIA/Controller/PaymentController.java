package com.IIA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Models.Payment;
import com.IIA.Payloads.PaymentRequest;
import com.IIA.Repositories.PaymentRespository;
import com.IIA.Service.PaymentService;
@CrossOrigin
@RestController
@RequestMapping("/api/payments")
public class PaymentController {
	@Autowired
    private PaymentService paymentService;

    @Autowired
    private PaymentRespository paymentRepository;
    
    // GET /api/payments - retrieve all payments
    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    // GET /api/payments/{id} - retrieve a payment by id
    @GetMapping("/payment/{id}")
    public ResponseEntity<Payment> getPayment(@PathVariable Long id) {
        Payment payment = paymentService.getPaymentById(id);
        return ResponseEntity.ok(payment);
    }


    // POST /api/payments - create a new payment
    @PostMapping("/create")
    public ResponseEntity<Payment> createPayment(@RequestBody PaymentRequest request) {
        Payment payment = paymentService.createPayment(request);
        return ResponseEntity.ok(payment);
    }

    // PUT /api/payments/{id} - update an existing payment
    @PutMapping("/update/{id}")
    public ResponseEntity<Payment> updatePayment(@PathVariable Long id, @RequestBody Payment paymentDetails) {
        Payment updated = paymentService.updatePayment(id, paymentDetails);
        return ResponseEntity.ok(updated);  // <- this could break if Payment has circular references
    }


    // DELETE /api/payments/{id} - delete a payment
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        paymentService.deletePayment(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/vendor/{vendorId}")
    public ResponseEntity<List<Payment>> getPaymentsByVendorId(@PathVariable Long vendorId) {
        List<Payment> payments = paymentRepository.findPaymentsWithDetailsByVendorId(vendorId);
        if (payments.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(payments);
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllTotalPayment(){
    	List<PaymentRequest> request = paymentService.getAllTotalPayment();
    	return ResponseEntity.ok(request);
    }

}
