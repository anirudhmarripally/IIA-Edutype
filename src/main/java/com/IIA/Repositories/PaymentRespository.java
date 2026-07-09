package com.IIA.Repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.IIA.Models.Payment;

public interface PaymentRespository extends JpaRepository<Payment, Long>{
	
	@Query("SELECT p FROM Payment p " +
		       "JOIN FETCH p.vendorEnquiry " +
		       "JOIN FETCH p.subscriptionPlan " +
		       "WHERE p.vendorEnquiry.vendorId = :vendorId")
		List<Payment> findPaymentsWithDetailsByVendorId(@Param("vendorId") Long vendorId);


	@Query("SELECT p FROM Payment p " +
		       "JOIN FETCH p.vendorEnquiry " +
		       "JOIN FETCH p.subscriptionPlan " +
		       "WHERE p.id = :id")
		Optional<Payment> findFullPaymentById(@Param("id") Long id);
}
