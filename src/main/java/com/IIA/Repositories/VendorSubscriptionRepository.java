package com.IIA.Repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.IIA.Helper.EnumCollections.SubscriptionStatus;
import com.IIA.Models.VendorSubscription;


public interface VendorSubscriptionRepository extends JpaRepository<VendorSubscription, Long>{


	Optional<VendorSubscription> findTopByVendorEnquiry_VendorIdOrderByEndDateDesc(Long vendorId);

//	Optional<VendorSubscription> findByVendorEnquiry_VendorId(Long vendorId);

	@Query("SELECT vs FROM VendorSubscription vs " +
		       "JOIN FETCH vs.vendorEnquiry ve " +
		       "JOIN FETCH vs.subscriptionPlan sp " +
		       "JOIN FETCH vs.payment p " +
		       "JOIN FETCH p.vendorEnquiry pev " +
		       "JOIN FETCH p.subscriptionPlan psp " +
		       "WHERE ve.vendorId = :vendorId")
		Optional<VendorSubscription> findFullSubscriptionByVendorId(@Param("vendorId") Long vendorId);
	@Query("SELECT vs FROM VendorSubscription vs " +
		       "JOIN FETCH vs.vendorEnquiry ve " +
		       "JOIN FETCH vs.subscriptionPlan sp " +
		       "JOIN FETCH vs.payment p " +
		       "JOIN FETCH p.vendorEnquiry pev " +
		       "JOIN FETCH p.subscriptionPlan psp")
		List<VendorSubscription> findAllWithFullDetails();

//	boolean existsByPayment(Payment payment);

	boolean existsByPayment_Id(Long id);
	
	VendorSubscription findByVendorEnquiryVendorId(Long vendorId);

	Optional<VendorSubscription> findTopByVendorEnquiryVendorIdOrderByStartDateDesc(Long vendorId);

	Optional<VendorSubscription> findTopByVendorEnquiryVendorIdAndStatusOrderByStartDateDesc(Long vendorId,
			SubscriptionStatus active);

}
