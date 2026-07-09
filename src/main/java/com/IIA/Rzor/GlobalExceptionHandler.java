package com.IIA.Rzor;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.razorpay.RazorpayException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(RazorpayException.class)
    public ResponseEntity<Map<String, String>> handleRazorpayError(RazorpayException e) {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Payment gateway error");
        error.put("details", e.getMessage());
        return ResponseEntity.status(502).body(error);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGeneralError(Exception e) {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Internal server error");
        // Include only in development:
        error.put("message", e.getMessage()); 
        return ResponseEntity.internalServerError().body(error);
    }
}
