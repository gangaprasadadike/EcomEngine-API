package com.alpha.EcomersWeb.DTOs;

import java.util.List;

import com.alpha.EcomersWeb.Entities.Address;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class RegistrationCustomerDTO {
	@Size(min = 2, max = 20)
	private String name;
	@Positive
	@Min(1000000000L)
	@Max(9999999999L)
	private Long mobileno;
	@Email
	private String mail;
	private List<Address> address;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Long getMobileno() {
		return mobileno;
	}
	public void setMobileno(Long mobileno) {
		this.mobileno = mobileno;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public List<Address> getAddress() {
		return address;
	}
	public void setAddress(List<Address> address) {
		this.address = address;
	}
	public RegistrationCustomerDTO(String name, Long mobileno, String mail, List<Address> address) {
		super();
		this.name = name;
		this.mobileno = mobileno;
		this.mail = mail;
		this.address = address;
	}
	public RegistrationCustomerDTO() {
		super();
	}
	
	
	
	
}
