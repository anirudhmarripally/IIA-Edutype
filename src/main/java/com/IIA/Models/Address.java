package com.IIA.Models;

import com.IIA.Helper.EnumCollections.AddressCategory;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
//import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Address {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String doorNumber;
	private AddressCategory addressCategory;
	private String landMark;
	private String city;
	private String state;
	private String country;
	private String pinCode;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id")
	@JsonIgnore
	private User user;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDoorNumber() {
		return doorNumber;
	}

	public void setDoorNumber(String doorNumber) {
		this.doorNumber = doorNumber;
	}

	public AddressCategory getAddressCategory() {
		return addressCategory;
	}

	public void setAddressCategory(AddressCategory addressCategory) {
		this.addressCategory = addressCategory;
	}

	public String getLandMark() {
		return landMark;
	}

	public void setLandMark(String landMark) {
		this.landMark = landMark;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getPinCode() {
		return pinCode;
	}

	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Address(Long id, String doorNumber, AddressCategory addressCategory, String landMark, String city,
			String state, String country, String pinCode, User user) {
		super();
		this.id = id;
		this.doorNumber = doorNumber;
		this.addressCategory = addressCategory;
		this.landMark = landMark;
		this.city = city;
		this.state = state;
		this.country = country;
		this.pinCode = pinCode;
		this.user = user;
	}

	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}

}
