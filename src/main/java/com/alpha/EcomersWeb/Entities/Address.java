package com.alpha.EcomersWeb.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;


@Entity
public class Address {
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	@Size(min = 2, max = 20)
	private String city;
	
	private Integer pincode;
	@Size(min = 4, max = 20)
	private String state;
	@Size(min = 3, max = 20)
	private String country;
	@Size(min = 5, max = 50)
	private String addressDiscription;
	@Positive
	@Min(1000000000L)
	@Max(9999999999L)
	private Long mobileno;

	private String addressType;
	
   @ManyToOne
   @JsonIgnore
  private Customer customer;
   
   @ManyToOne
   @JsonIgnore
   @JoinColumn(name = "admin_id")
   private Admin admin;

public Integer getId() {
	return id;
}

public void setId(Integer id) {
	this.id = id;
}

public String getCity() {
	return city;
}

public void setCity(String city) {
	this.city = city;
}

public Integer getPincode() {
	return pincode;
}

public void setPincode(Integer pincode) {
	this.pincode = pincode;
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

public String getAddressDiscription() {
	return addressDiscription;
}

public void setAddressDiscription(String addressDiscription) {
	this.addressDiscription = addressDiscription;
}

public Long getMobileno() {
	return mobileno;
}

public void setMobileno(Long mobileno) {
	this.mobileno = mobileno;
}

public String getAddressType() {
	return addressType;
}

public void setAddressType(String addressType) {
	this.addressType = addressType;
}

public Customer getCustomer() {
	return customer;
}

public void setCustomer(Customer customer) {
	this.customer = customer;
}



public Admin getAdmin() {
	return admin;
}

public void setAdmin(Admin admin) {
	this.admin = admin;
}



public Address(String city, Integer pincode, String state, String country, String addressDiscription, Long mobileno,
		String addressType, Customer customer, Admin admin) {
	super();
	this.city = city;
	this.pincode = pincode;
	this.state = state;
	this.country = country;
	this.addressDiscription = addressDiscription;
	this.mobileno = mobileno;
	this.addressType = addressType;
	this.customer = customer;
	this.admin = admin;
}

public Address() {
	super();
}
	
	
	
}
