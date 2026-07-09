package com.IIA.Models;

import java.time.LocalDateTime;

import com.IIA.Helper.EnumCollections.TicketStatus;
import com.IIA.Helper.EnumCollections.TicketType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_tickets")
public class OrderTicket {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "register_id", nullable = true)
	@JsonIgnore
	private CourseRegister courseRegister;
	// ✅ Link to the user who raised the ticket
	private Long userId;
	@Enumerated(EnumType.STRING)
	private TicketType ticketType;
	@Enumerated(EnumType.STRING)
	private TicketStatus status = TicketStatus.OPEN;
	@Column(columnDefinition = "TEXT")
	private String message;
	@Lob
	@Column(columnDefinition = "MEDIUMBLOB")
	private byte[] attachmentUrl; // optional proof/screenshot
	private LocalDateTime createdAt = LocalDateTime.now();
	private LocalDateTime resolvedAt;
	@Column(columnDefinition = "TEXT")
	private String adminResponse;

	@JsonProperty(value = "orderId")
	public Long orderId() {
		return courseRegister != null ? courseRegister.getId() : null;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public CourseRegister getCourseRegister() {
		return courseRegister;
	}

	public void setCourseRegister(CourseRegister courseRegister) {
		this.courseRegister = courseRegister;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public TicketType getTicketType() {
		return ticketType;
	}

	public void setTicketType(TicketType ticketType) {
		this.ticketType = ticketType;
	}

	public TicketStatus getStatus() {
		return status;
	}

	public void setStatus(TicketStatus status) {
		this.status = status;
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

	public String getAdminResponse() {
		return adminResponse;
	}

	public void setAdminResponse(String adminResponse) {
		this.adminResponse = adminResponse;
	}

	public OrderTicket(Long id, CourseRegister courseRegister, Long userId, TicketType ticketType, TicketStatus status,
			String message, byte[] attachmentUrl, LocalDateTime createdAt, LocalDateTime resolvedAt,
			String adminResponse) {
		super();
		this.id = id;
		this.courseRegister = courseRegister;
		this.userId = userId;
		this.ticketType = ticketType;
		this.status = status;
		this.message = message;
		this.attachmentUrl = attachmentUrl;
		this.createdAt = createdAt;
		this.resolvedAt = resolvedAt;
		this.adminResponse = adminResponse;
	}

	public OrderTicket() {
		super();
		// TODO Auto-generated constructor stub
	}

}
