package com.IIA.Payloads;

import com.IIA.Helper.EnumCollections.VendorTicketType;

public class CreateVendorTicketRequest {

	private Long vendorId;
	private VendorTicketType ticketType;
	private String message;
	private byte[] attachmentUrl;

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

}
