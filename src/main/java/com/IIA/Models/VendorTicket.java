package com.IIA.Models;

import java.time.LocalDateTime;

import com.IIA.Helper.EnumCollections.TicketStatus;
import com.IIA.Helper.EnumCollections.VendorTicketType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "vendor_tickets")
public class VendorTicket {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long vendorId;
	@Enumerated(EnumType.STRING)
	private VendorTicketType ticketType;
	private String message;
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] attachmentUrl; // Optional
	@Enumerated(EnumType.STRING)
	private TicketStatus status = TicketStatus.OPEN;
	private String adminResponse;
	private LocalDateTime createdAt = LocalDateTime.now();
	private LocalDateTime resolvedAt;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getVendorId() {
		return vendorId;
	}

	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
	}

	public VendorTicketType getTicketType() {
		return ticketType;
	}

	public void setTicketType(VendorTicketType ticketType) {
		this.ticketType = ticketType;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public byte[] getAttachmentUrl() {
		return attachmentUrl;
	}

	public void setAttachmentUrl(byte[] attachmentUrl) {
		this.attachmentUrl = attachmentUrl;
	}

	public TicketStatus getStatus() {
		return status;
	}

	public void setStatus(TicketStatus status) {
		this.status = status;
	}

	public String getAdminResponse() {
		return adminResponse;
	}

	public void setAdminResponse(String adminResponse) {
		this.adminResponse = adminResponse;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getResolvedAt() {
		return resolvedAt;
	}

	public void setResolvedAt(LocalDateTime resolvedAt) {
		this.resolvedAt = resolvedAt;
	}

	public VendorTicket(Long id, Long vendorId, VendorTicketType ticketType, String message, byte[] attachmentUrl,
			TicketStatus status, String adminResponse, LocalDateTime createdAt, LocalDateTime resolvedAt) {
		super();
		this.id = id;
		this.vendorId = vendorId;
		this.ticketType = ticketType;
		this.message = message;
		this.attachmentUrl = attachmentUrl;
		this.status = status;
		this.adminResponse = adminResponse;
		this.createdAt = createdAt;
		this.resolvedAt = resolvedAt;
	}

	public VendorTicket() {
		super();
		// TODO Auto-generated constructor stub
	}

}
