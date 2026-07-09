package com.IIA.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Helper.EnumCollections.TicketStatus;
import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.VendorTicket;
import com.IIA.Payloads.CreateVendorTicketRequest;
import com.IIA.Repositories.VendorTicketRepository;
import com.IIA.Service.VendorTicketService;



@RestController
@RequestMapping("/vendor-tickets")
@CrossOrigin("*")
public class VendorTicketController {
	@Autowired
	private VendorTicketService vendorTicketService;

	@Autowired
	private VendorTicketRepository ticketRepo;

	@PostMapping("/create")
	public ResponseEntity<VendorTicket> createTicket(@RequestBody CreateVendorTicketRequest request) {
		return ResponseEntity.ok(vendorTicketService.createTicket(request));
	}

	@GetMapping("/vendor/{vendorId}")
	public ResponseEntity<List<VendorTicket>> getVendorTickets(@PathVariable Long vendorId) {
		return ResponseEntity.ok(vendorTicketService.getTicketsByVendorId(vendorId));
	}

	@GetMapping("/all") // Admin usage
	public ResponseEntity<List<VendorTicket>> getAllTickets() {
		return ResponseEntity.ok(vendorTicketService.getAllTickets());
	}

	@PatchMapping("/respond/{ticketId}")
	public ResponseEntity<VendorTicket> respondToTicket(@PathVariable Long ticketId,
			@RequestParam String responseMessage, @RequestParam TicketStatus status) {

		VendorTicket ticket = ticketRepo.findById(ticketId)
				.orElseThrow(() -> new ResourceNotFoundException("Ticket not found with ID: " + ticketId));

		ticket.setAdminResponse(responseMessage);
		ticket.setStatus(status);

		if (status == TicketStatus.RESOLVED || status == TicketStatus.REJECTED) {
			ticket.setResolvedAt(LocalDateTime.now());
		}

		VendorTicket updatedTicket = ticketRepo.save(ticket);
		return ResponseEntity.ok(updatedTicket);
	}

	@GetMapping("/{ticketId}")
	public ResponseEntity<VendorTicket> getVendorTicketById(@PathVariable Long ticketId) {
		VendorTicket ticket = vendorTicketService.getVendorTicketById(ticketId);
		return ResponseEntity.ok(ticket);
	}

}
