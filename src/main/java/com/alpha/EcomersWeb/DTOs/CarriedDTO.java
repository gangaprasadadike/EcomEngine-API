package com.alpha.EcomersWeb.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;

public class CarriedDTO {
	
	private  String name;
	
	@Positive
	@Min(1000000000L)
	@Max(9999999999L)
	private Long mobno;
	@Email
	private String mail;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Long getMobno() {
		return mobno;
	}
	public void setMobno(Long mobno) {
		this.mobno = mobno;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public CarriedDTO(String name, Long mobno, String mail) {
		super();
		this.name = name;
		this.mobno = mobno;
		this.mail = mail;
	}
	public CarriedDTO() {
		super();
	}
	@Override
	public String toString() {
		return "CarriedDTO [name=" + name + ", mobno=" + mobno + ", mail=" + mail + "]";
	}
	
	
}
