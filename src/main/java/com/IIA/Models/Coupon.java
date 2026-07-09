package com.IIA.Models;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.IIA.Helper.EnumCollections.CouponType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Coupon {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String code; // Unique coupon code
	private BigDecimal discountAmount; // Fixed discount
	private BigDecimal discountPercent; // Optional % discount

	private LocalDate startDate;
	private LocalDate endDate;

	private boolean active = true;
	private boolean platformLevel = false; // true = platform-wide, false = vendor-specific

	private Long vendorId; // For vendor-level coupons; null if platform-level

	private Integer usageLimit; // Max times coupon can be used
	private Integer usedCount = 0;

	private BigDecimal minOrderAmount; // Minimum order value for coupon

	@Enumerated(EnumType.STRING)
	private CouponType type; // Example: FLAT, PERCENTAGE

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public BigDecimal getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(BigDecimal discountAmount) {
		this.discountAmount = discountAmount;
	}

	public BigDecimal getDiscountPercent() {
		return discountPercent;
	}

	public void setDiscountPercent(BigDecimal discountPercent) {
		this.discountPercent = discountPercent;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public boolean isPlatformLevel() {
		return platformLevel;
	}

	public void setPlatformLevel(boolean platformLevel) {
		this.platformLevel = platformLevel;
	}

	public Long getVendorId() {
		return vendorId;
	}

	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
	}

	public Integer getUsageLimit() {
		return usageLimit;
	}

	public void setUsageLimit(Integer usageLimit) {
		this.usageLimit = usageLimit;
	}

	public Integer getUsedCount() {
		return usedCount;
	}

	public void setUsedCount(Integer usedCount) {
		this.usedCount = usedCount;
	}

	public BigDecimal getMinOrderAmount() {
		return minOrderAmount;
	}

	public void setMinOrderAmount(BigDecimal minOrderAmount) {
		this.minOrderAmount = minOrderAmount;
	}

	public CouponType getType() {
		return type;
	}

	public void setType(CouponType type) {
		this.type = type;
	}

	public Coupon(Long id, String code, BigDecimal discountAmount, BigDecimal discountPercent, LocalDate startDate,
			LocalDate endDate, boolean active, boolean platformLevel, Long vendorId, Integer usageLimit,
			Integer usedCount, BigDecimal minOrderAmount, CouponType type) {
		super();
		this.id = id;
		this.code = code;
		this.discountAmount = discountAmount;
		this.discountPercent = discountPercent;
		this.startDate = startDate;
		this.endDate = endDate;
		this.active = active;
		this.platformLevel = platformLevel;
		this.vendorId = vendorId;
		this.usageLimit = usageLimit;
		this.usedCount = usedCount;
		this.minOrderAmount = minOrderAmount;
		this.type = type;
	}

	public Coupon() {
		super();
		// TODO Auto-generated constructor stub
	}

}
