package com.IIA.Rzor;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.http.HttpMethod;

import org.apache.commons.codec.binary.Hex;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import org.springframework.http.MediaType;

import com.razorpay.Order;
import com.razorpay.Payment;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

@Service
public class PaymentRzorService {

    @Autowired
    private RazorpayClient razorpayClient;
    
    private final String keyId;
    private final String keySecret;

    @Autowired
    public PaymentRzorService(
        @Value("${razorpay.key_id}") String keyId,
        @Value("${razorpay.key_secret}") String keySecret
    ) {
        this.keyId = keyId;
        this.keySecret = keySecret;
    }


    public String createOrder(Double amount, String currency, String receipt, Map<String, Object> notes) throws RazorpayException {
        JSONObject orderRequest = new JSONObject();
        // Razorpay expects amount in smallest currency unit (paise for INR)
        int amountInPaise = (int) Math.round(amount * 100);
        orderRequest.put("amount", amountInPaise);
        orderRequest.put("currency", currency);
        orderRequest.put("receipt", receipt);
        orderRequest.put("payment_capture", 0); // 0 means manual capture. Use 1 for automatic.
        if (notes != null && !notes.isEmpty()) {
            orderRequest.put("notes", new JSONObject(notes));
        }
        Order order = razorpayClient.orders.create(orderRequest);
        return order.get("id").toString();
    }

    public String capturePayment(String paymentId, Double amount) throws RazorpayException {
        try {
            // Convert to integer paise
            int amountInPaise = (int) Math.round(amount * 100);
            
            JSONObject captureRequest = new JSONObject();
            captureRequest.put("amount", amountInPaise);
            
            Payment payment = razorpayClient.payments.capture(paymentId, captureRequest);
            return payment.get("status");
        } catch (RazorpayException e) {
            System.err.println("Capture Error: " + e.getMessage());
            System.err.println("Payment ID: " + paymentId);
            throw e;
        }
    }
    
    public boolean verifySignature(String orderId, String paymentId, String signature) {
        String payload = orderId + "|" + paymentId;
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(keySecret.getBytes(), "HmacSHA256"));
            byte[] bytes = mac.doFinal(payload.getBytes());
            String generatedSignature = new String(Hex.encodeHex(bytes));
            return generatedSignature.equals(signature);
        } catch (Exception e) {
            return false;
        }
    }
    public boolean verifyCheckoutSignature(String orderId, String paymentId, String signature) {
        String payload = orderId + "|" + paymentId;
        return verifySignature(payload, signature, payload);
    }


	public boolean verifyWebhookSignature(String payload, String signature) {
		  return verifySignature(payload, signature, signature);
	}
//	public String createPaymentLink(Double amount, String phoneNumber) {
//		try {
//	    String url = "https://api.razorpay.com/v1/payment_links";
//	    RestTemplate restTemplate = new RestTemplate();
//
//	    // request body
//	    Map<String, Object> requestBody = new HashMap<>();
//	    requestBody.put("amount", (int)(amount * 100)); 
//	    requestBody.put("currency", "INR");
//	    requestBody.put("description", "Order Payment");
//
//	    Map<String, Object> customer = new HashMap<>();
//	    customer.put("contact", phoneNumber);
//	    requestBody.put("customer", customer);
//
//	    Map<String, Object> notify = new HashMap<>();
//	    notify.put("sms", true);
//	    requestBody.put("notify", notify);
//
//	    HttpHeaders headers = new HttpHeaders();
//	    headers.setContentType(MediaType.APPLICATION_JSON);
//	    String auth = "<YOUR_KEY_ID>" + ":" + "<YOUR_KEY_SECRET>";
//	    String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());
//	    headers.set("Authorization", "Basic " + encodedAuth);
//
//	    HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
//
//	    ResponseEntity<Map> response = restTemplate.exchange(
//	        url, HttpMethod.POST, entity, Map.class
//	    );
//	    Map<String, Object> responseBody = response.getBody();
//	    return responseBody.get("short_url").toString();
//		 } catch (Exception e) {
//		        System.err.println("Error creating payment link: " + e.getMessage());
//		        throw new RuntimeException("Error creating payment link", e);
//		    }
//	
//			
//		}
		


}
