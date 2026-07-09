package com.IIA.Models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Wallet {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id")
	@JsonIgnore
	private User user;

	private BigDecimal selfLoadedAmount = BigDecimal.ZERO;
	private BigDecimal companyLoadedAmount = BigDecimal.ZERO;
	private BigDecimal cashbackAmount = BigDecimal.ZERO;

	private BigDecimal totalBalance = BigDecimal.ZERO;

	private LocalDateTime createdAt = LocalDateTime.now();

	@JsonProperty("userId")
	public Long userId() {
		return user!=null ? user.getId() : null;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public BigDecimal getSelfLoadedAmount() {
		return selfLoadedAmount;
	}

	public void setSelfLoadedAmount(BigDecimal selfLoadedAmount) {
		this.selfLoadedAmount = selfLoadedAmount;
	}

	public BigDecimal getCompanyLoadedAmount() {
		return companyLoadedAmount;
	}

	public void setCompanyLoadedAmount(BigDecimal companyLoadedAmount) {
		this.companyLoadedAmount = companyLoadedAmount;
	}

	public BigDecimal getCashbackAmount() {
		return cashbackAmount;
	}

	public void setCashbackAmount(BigDecimal cashbackAmount) {
		this.cashbackAmount = cashbackAmount;
	}

	public BigDecimal getTotalBalance() {
		return totalBalance;
	}

	public void setTotalBalance(BigDecimal totalBalance) {
		this.totalBalance = totalBalance;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Wallet(Long id, User user, BigDecimal selfLoadedAmount, BigDecimal companyLoadedAmount,
			BigDecimal cashbackAmount, BigDecimal totalBalance, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.user = user;
		this.selfLoadedAmount = selfLoadedAmount;
		this.companyLoadedAmount = companyLoadedAmount;
		this.cashbackAmount = cashbackAmount;
		this.totalBalance = totalBalance;
		this.createdAt = createdAt;
	}

	public Wallet() {
		super();
		// TODO Auto-generated constructor stub
	}

}
