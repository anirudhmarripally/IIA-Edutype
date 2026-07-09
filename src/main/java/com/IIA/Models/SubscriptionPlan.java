package com.IIA.Models;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import com.IIA.Helper.EnumCollections.BusinessModule;
import com.IIA.Helper.EnumCollections.PlanType;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "subscription_plans")
public class SubscriptionPlan {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private PlanType planType;
	private BigDecimal price;
	private Integer days;
	private String description;
	@ElementCollection(targetClass = BusinessModule.class)
	@Enumerated(EnumType.STRING)
	@CollectionTable(name = "subscription_plan_business_modules", joinColumns = @JoinColumn(name = "id"))
	@Column(name = "module")
	private Set<BusinessModule> businessModules = new HashSet<>();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public PlanType getPlanType() {
		return planType;
	}

	public void setPlanType(PlanType planType) {
		this.planType = planType;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Integer getDays() {
		return days;
	}

	public void setDays(Integer days) {
		this.days = days;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Set<BusinessModule> getBusinessModules() {
		return businessModules;
	}

	public void setBusinessModules(Set<BusinessModule> businessModules) {
		this.businessModules = businessModules;
	}

	public SubscriptionPlan(Long id, String name, PlanType planType, BigDecimal price, Integer days, String description,
			Set<BusinessModule> businessModules) {
		super();
		this.id = id;
		this.name = name;
		this.planType = planType;
		this.price = price;
		this.days = days;
		this.description = description;
		this.businessModules = businessModules;
	}

	public SubscriptionPlan() {
		super();
		// TODO Auto-generated constructor stub
	}

}
