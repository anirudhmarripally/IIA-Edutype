package com.IIA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Helper.EnumCollections.TicketStatus;
import com.IIA.Models.OrderTicket;
import com.IIA.Payloads.CreateTicketRequest;
import com.IIA.Payloads.OrderTicketWithOrderDetailsResponse;
import com.IIA.Service.OrderTicketService;


@RestController
@RequestMapping("/tickets")
@CrossOrigin(origins = "*")
public class OrderTicketController {
   @Autowired
   private OrderTicketService ticketService;
   @PostMapping("/create")
   public ResponseEntity<OrderTicket> createTicket(@RequestBody OrderTicket ticket) {
       return ResponseEntity.ok(ticketService.createTicket(ticket));
   }
   @GetMapping("/user/{userId}")
   public ResponseEntity<List<OrderTicket>> getByUser(@PathVariable Long userId) {
       return ResponseEntity.ok(ticketService.getTicketsByUserId(userId));
   }
   @GetMapping("/order/{orderId}")
   public ResponseEntity<List<OrderTicket>> getByOrder(@PathVariable Long orderId) {
       return ResponseEntity.ok(ticketService.getTicketsByOrderId(orderId));
   }
   @PutMapping("/update-status/{ticketId}")
   public ResponseEntity<OrderTicket> updateStatus(
           @PathVariable Long ticketId,
           @RequestParam TicketStatus status,
           @RequestParam(required = false) String adminResponse) {
       return ResponseEntity.ok(ticketService.updateTicketStatus(ticketId, status, adminResponse));
   }
  
   @PostMapping("/create/{orderId}")
   public ResponseEntity<OrderTicketWithOrderDetailsResponse> createTicketByOrderId(
           @PathVariable Long orderId,
           @RequestBody CreateTicketRequest request) {
       OrderTicketWithOrderDetailsResponse response = ticketService.createTicketByOrderId(orderId, request);
       return ResponseEntity.ok(response);
   }
  
   @GetMapping("/all")
   public ResponseEntity<List<OrderTicket>> getAllTickets() {
       List<OrderTicket> tickets = ticketService.getAllTickets();
       return ResponseEntity.ok(tickets);
   }
   @GetMapping("/{id}")
   public ResponseEntity<?> getTicket(@PathVariable Long id) {
	   OrderTicket ticket = ticketService.getTicket(id);
	   return ResponseEntity.ok(ticket);
   }
}
