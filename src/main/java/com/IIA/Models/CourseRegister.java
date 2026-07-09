package com.IIA.Models;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.IIA.Helper.EnumCollections.CourseRegistrationStatus;
import com.IIA.Helper.EnumCollections.OrderStatus;
import com.IIA.Helper.EnumCollections.PaymentMode;
import com.IIA.Helper.EnumCollections.PaymentStatus;
import com.IIA.Helper.EnumCollections.ProgramType;
import com.IIA.Helper.EnumCollections.WalletBalanceType;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "course_register")
public class CourseRegister {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long userId;
	private String userName;
	private LocalDate registeredDate;
	private String transactionId;

	private BigDecimal price;
	private BigDecimal gst;
	private BigDecimal grandTotal;
	private BigDecimal platformCharges;

	private CourseRegistrationStatus registrationStatus;
	private PaymentStatus paymentStatus;
	private PaymentMode paymentMode;
	private WalletBalanceType walletBalanceType;
	private OrderStatus orderStatus;

	private boolean attended;
	private LocalDateTime joinedAt;

	private String name;
	private String email;
	private String phoneNumber;

	@OneToMany(mappedBy = "courseRegister", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference
	private List<CourseRegisterItem> items = new ArrayList<>();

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

	public LocalDate getRegisteredDate() {
		return registeredDate;
	}

	public void setRegisteredDate(LocalDate registeredDate) {
		this.registeredDate = registeredDate;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public BigDecimal getPlatformCharges() {
		return platformCharges;
	}

	public void setPlatformCharges(BigDecimal platformCharges) {
		this.platformCharges = platformCharges;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public BigDecimal getGst() {
		return gst;
	}

	public void setGst(BigDecimal gst) {
		this.gst = gst;
	}

	public BigDecimal getGrandTotal() {
		return grandTotal;
	}

	public void setGrandTotal(BigDecimal grandTotal) {
		this.grandTotal = grandTotal;
	}

	public boolean isAttended() {
		return attended;
	}

	public void setAttended(boolean attended) {
		this.attended = attended;
	}

	public LocalDateTime getJoinedAt() {
		return joinedAt;
	}

	public void setJoinedAt(LocalDateTime joinedAt) {
		this.joinedAt = joinedAt;
	}

	public CourseRegistrationStatus getRegistrationStatus() {
		return registrationStatus;
	}

	public void setRegistrationStatus(CourseRegistrationStatus registrationStatus) {
		this.registrationStatus = registrationStatus;
	}

	public PaymentStatus getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(PaymentStatus paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public List<CourseRegisterItem> getItems() {
		return items;
	}

	public void setItems(List<CourseRegisterItem> items) {
		this.items = items;
	}

	public PaymentMode getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(PaymentMode paymentMode) {
		this.paymentMode = paymentMode;
	}

	public WalletBalanceType getWalletBalanceType() {
		return walletBalanceType;
	}

	public void setWalletBalanceType(WalletBalanceType walletBalanceType) {
		this.walletBalanceType = walletBalanceType;
	}

	public OrderStatus getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(OrderStatus orderStatus) {
		this.orderStatus = orderStatus;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public CourseRegister(Long id, Long userId, String userName, LocalDate registeredDate, String transactionId,
			BigDecimal price, BigDecimal gst, BigDecimal grandTotal, BigDecimal platformCharges,
			CourseRegistrationStatus registrationStatus, PaymentStatus paymentStatus, PaymentMode paymentMode,
			WalletBalanceType walletBalanceType, OrderStatus orderStatus, boolean attended, LocalDateTime joinedAt,
			String name, String email, String phoneNumber, List<CourseRegisterItem> items) {
		super();
		this.id = id;
		this.userId = userId;
		this.userName = userName;
		this.registeredDate = registeredDate;
		this.transactionId = transactionId;
		this.price = price;
		this.gst = gst;
		this.grandTotal = grandTotal;
		this.platformCharges = platformCharges;
		this.registrationStatus = registrationStatus;
		this.paymentStatus = paymentStatus;
		this.paymentMode = paymentMode;
		this.walletBalanceType = walletBalanceType;
		this.orderStatus = orderStatus;
		this.attended = attended;
		this.joinedAt = joinedAt;
		this.name = name;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.items = items;
	}

	public CourseRegister() {
		super();
		// TODO Auto-generated constructor stub
	}

}
