package com.IIA.Payloads;

import com.IIA.Helper.EnumCollections.TicketType;

public class CreateTicketRequest {
	
	private Long userId;
	private TicketType ticketType;
	private String message;
	private byte[] attachmentUrl;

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

	public CreateTicketRequest(Long userId, TicketType ticketType, String message, byte[] attachmentUrl) {
		super();
		this.userId = userId;
		this.ticketType = ticketType;
		this.message = message;
		this.attachmentUrl = attachmentUrl;
	}

	public CreateTicketRequest() {
		super();
		// TODO Auto-generated constructor stub
	}

}
