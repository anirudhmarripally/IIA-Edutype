package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.VendorTicket;

public interface VendorTicketRepository extends JpaRepository<VendorTicket, Long>{

	List<VendorTicket> findByVendorId(Long vendorId);

}
