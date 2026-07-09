package com.IIA.Service;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Helper.EnumCollections.TicketStatus;
import com.IIA.Helper.ResourceNotFoundException;
import com.IIA.Models.CourseRegister;
import com.IIA.Models.OrderTicket;
import com.IIA.Payloads.CreateTicketRequest;
import com.IIA.Payloads.OrderTicketWithOrderDetailsResponse;
import com.IIA.Repositories.CourseRegisterRepository;
import com.IIA.Repositories.OrderTicketRepository;


@Service
public class OrderTicketService {
	@Autowired
	private OrderTicketRepository ticketRepo;
	@Autowired
	private CourseRegisterRepository ordersRepo;

	
	public OrderTicket createTicket(OrderTicket ticket) {
		 System.out.println("Incoming ticket: " + ticket);
		ticket.setCreatedAt(LocalDateTime.now());
		ticket.setStatus(TicketStatus.OPEN);
		return ticketRepo.save(ticket);
	}

	
	public List<OrderTicket> getTicketsByUserId(Long userId) {
		return ticketRepo.findByUserId(userId);
	}

	
	public List<OrderTicket> getTicketsByOrderId(Long orderId) {
		return ticketRepo.findByCourseRegister_Id(orderId);
	}

	
	public OrderTicketWithOrderDetailsResponse createTicketByOrderId(Long orderId, CreateTicketRequest request) {
		CourseRegister order = ordersRepo.findById(orderId)
				.orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + orderId));
		System.out.println("Incoming ticket: " + request);
		OrderTicket ticket = new OrderTicket();
		ticket.setCourseRegister(order);
		ticket.setUserId(request.getUserId());
		ticket.setTicketType(request.getTicketType());
		ticket.setMessage(request.getMessage());
		ticket.setAttachmentUrl(request.getAttachmentUrl());
		ticket.setStatus(TicketStatus.OPEN);
		ticket.setCreatedAt(LocalDateTime.now());
		OrderTicket savedTicket = ticketRepo.save(ticket);
		return new OrderTicketWithOrderDetailsResponse(savedTicket, order);
	}

	
	public OrderTicket updateTicketStatus(Long ticketId, TicketStatus status, String adminResponse) {
		return ticketRepo.findById(ticketId).map(ticket -> {
			ticket.setStatus(status);
			ticket.setAdminResponse(adminResponse);
			if (status == TicketStatus.RESOLVED || status == TicketStatus.REJECTED) {
				ticket.setResolvedAt(LocalDateTime.now());
			}
			return ticketRepo.save(ticket);
		}).orElseThrow(() -> new RuntimeException("Ticket not found with ID: " + ticketId));
	}

	
	public List<OrderTicket> getAllTickets() {
		return ticketRepo.findAll();
	}

	
	public OrderTicket getTicket(Long id) {
		return ticketRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("ticket not found"));
	}
}
