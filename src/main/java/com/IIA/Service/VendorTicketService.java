package com.IIA.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.EnumCollections.TicketStatus;
import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.VendorTicket;
import com.IIA.Payloads.CreateVendorTicketRequest;
import com.IIA.Repositories.VendorTicketRepository;



@Service
public class VendorTicketService {
	
	@Autowired
	   private VendorTicketRepository ticketRepo;

	   public VendorTicket createTicket(CreateVendorTicketRequest request) {
	       VendorTicket ticket = new VendorTicket();
	       ticket.setVendorId(request.getVendorId());
	       ticket.setTicketType(request.getTicketType());
	       ticket.setMessage(request.getMessage());
	       ticket.setAttachmentUrl(request.getAttachmentUrl());
	       ticket.setStatus(TicketStatus.OPEN);
	       ticket.setCreatedAt(LocalDateTime.now());
	       return ticketRepo.save(ticket);
	   }
	  
	   public List<VendorTicket> getTicketsByVendorId(Long vendorId) {
	       return ticketRepo.findByVendorId(vendorId);
	   }
	
	   public List<VendorTicket> getAllTickets() {
	       return ticketRepo.findAll();
	   }
	 
	   public VendorTicket getVendorTicketById(Long ticketId) {
	       return ticketRepo.findById(ticketId)
	           .orElseThrow(() -> new ResourceNotFoundException("Vendor ticket not found with ID: " + ticketId));
	   }

}
