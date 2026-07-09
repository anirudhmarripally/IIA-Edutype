package com.IIA.Payloads;

import java.time.LocalDateTime;

import com.IIA.Helper.EnumCollections.TicketStatus;
import com.IIA.Helper.EnumCollections.TicketType;
import com.IIA.Models.CourseRegister;
import com.IIA.Models.OrderTicket;

public class OrderTicketWithOrderDetailsResponse {

	private Long ticketId;
	private Long userId;
	private TicketType ticketType;
	private TicketStatus status;
	private String message;
	private byte[] attachmentUrl;
	private LocalDateTime createdAt;
	private CourseRegister order;

	public Long getTicketId() {
		return ticketId;
	}

	public void setTicketId(Long ticketId) {
		this.ticketId = ticketId;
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

	public CourseRegister getOrder() {
		return order;
	}

	public void setOrder(CourseRegister order) {
		this.order = order;
	}

	public OrderTicketWithOrderDetailsResponse(Long ticketId, Long userId, TicketType ticketType, TicketStatus status,
			String message, byte[] attachmentUrl, LocalDateTime createdAt, CourseRegister order) {
		super();
		this.ticketId = ticketId;
		this.userId = userId;
		this.ticketType = ticketType;
		this.status = status;
		this.message = message;
		this.attachmentUrl = attachmentUrl;
		this.createdAt = createdAt;
		this.order = order;
	}

	public OrderTicketWithOrderDetailsResponse(OrderTicket ticket, CourseRegister order) {
        this.ticketId = ticket.getId();
        this.userId = ticket.getUserId();
        this.ticketType = ticket.getTicketType();
        this.status = ticket.getStatus();
        this.message = ticket.getMessage();
        this.attachmentUrl = ticket.getAttachmentUrl();
        this.createdAt = ticket.getCreatedAt();
        this.order = order;
    }

}
