package com.IIA.Models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "cart")
public class Cart {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long userId;

//	private LocalDateTime createdAt;
//
//	private boolean checkedOut;

	@OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference
	private List<CartItem> items = new ArrayList<>();

	private BigDecimal subtotal; // sum of all prices
	private BigDecimal gstTotal; // total GST
	private BigDecimal platformCharges; // extra charges
	private BigDecimal grandTotal;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public List<CartItem> getItems() {
		return items;
	}

	public void setItems(List<CartItem> items) {
		this.items = items;
	}

//	public LocalDateTime getCreatedAt() {
//		return createdAt;
//	}
//
//	public void setCreatedAt(LocalDateTime createdAt) {
//		this.createdAt = createdAt;
//	}
//
//	public boolean isCheckedOut() {
//		return checkedOut;
//	}
//
//	public void setCheckedOut(boolean checkedOut) {
//		this.checkedOut = checkedOut;
//	}

	public BigDecimal getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(BigDecimal subtotal) {
		this.subtotal = subtotal;
	}

	public BigDecimal getGstTotal() {
		return gstTotal;
	}

	public void setGstTotal(BigDecimal gstTotal) {
		this.gstTotal = gstTotal;
	}

	public BigDecimal getPlatformCharges() {
		return platformCharges;
	}

	public void setPlatformCharges(BigDecimal platformCharges) {
		this.platformCharges = platformCharges;
	}

	public BigDecimal getGrandTotal() {
		return grandTotal;
	}

	public void setGrandTotal(BigDecimal grandTotal) {
		this.grandTotal = grandTotal;
	}

	public Cart(Long id, Long userId, List<CartItem> items, BigDecimal subtotal, BigDecimal gstTotal,
			BigDecimal platformCharges, BigDecimal grandTotal) {
		super();
		this.id = id;
		this.userId = userId;
		this.items = items;
		this.subtotal = subtotal;
		this.gstTotal = gstTotal;
		this.platformCharges = platformCharges;
		this.grandTotal = grandTotal;
	}

	public Cart() {
		super();
		// TODO Auto-generated constructor stub
	}

}
