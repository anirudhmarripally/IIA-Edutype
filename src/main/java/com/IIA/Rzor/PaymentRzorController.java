package com.IIA.Rzor;


import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.razorpay.RazorpayException;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin("*")
public class PaymentRzorController {



    @Autowired
    private PaymentRzorService paymentRzorService;


    
    @PostMapping("/capture")
    public ResponseEntity<Map<String, String>> capturePayment(@RequestBody Map<String, String> payload) {
        try {
            String paymentId = payload.get("paymentId");
            Double amount = Double.valueOf(payload.get("amount"));
            
            String status = paymentRzorService.capturePayment(paymentId, amount);
            
            Map<String, String> response = new HashMap<>();
            response.put("status", status);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @PostMapping("/webhook")
    public ResponseEntity<String> handleWebhook(
        @RequestBody String payload,
        @RequestHeader("X-Razorpay-Signature") String signature) {
        
        if (paymentRzorService.verifyWebhookSignature(payload, signature)) {
            // Process payment events
            return ResponseEntity.ok("Webhook processed");
        }
        return ResponseEntity.status(401).body("Invalid signature");
    }
//    @PostMapping("/create-payment-link")
//    public ResponseEntity<?> createPaymentLink(@RequestBody Map<String, Object> payload) {
//        Double amount = Double.valueOf(payload.get("amount").toString());
//        String phoneNumber = payload.get("phoneNumber").toString();
//        String paymentUrl = paymentRzorService.createPaymentLink(amount, phoneNumber);
//        Map<String, String> response = new HashMap<>();
//        response.put("paymentUrl", paymentUrl);
//        return ResponseEntity.ok(response);
//    }
    
    @PostMapping("/create-order")
    public ResponseEntity<?> createOrder(@RequestBody Map<String, Object> payload) {
        try {
            // Mandatory
            Object amountObj = payload.get("amount");
            Object currencyObj = payload.get("currency");
            if (amountObj == null || currencyObj == null) {
                throw new IllegalArgumentException("Missing required fields 'amount' or 'currency'");
            }
            Double amount = Double.valueOf(amountObj.toString());
            String currency = currencyObj.toString();
            // Optional fields
            String receipt = payload.getOrDefault("receipt", "order_rcpt_" + System.currentTimeMillis()).toString();
            Map<String, Object> notes = (Map<String, Object>) payload.get("notes");
            String orderId = paymentRzorService.createOrder(amount, currency, receipt, notes);
            Map<String, String> response = new HashMap<>();
            response.put("orderId", orderId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> error = new HashMap<>();
            error.put("error", "Failed to create order");
            error.put("message", e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }




  
}
