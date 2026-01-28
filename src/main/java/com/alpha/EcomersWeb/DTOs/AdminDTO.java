package com.alpha.EcomersWeb.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class AdminDTO {
	@Size(min = 2, max = 20)
	private String name;
	  @Positive
	  @Min(1000000000L)
	  @Max(9999999999L)
	private Long moblino;
	  @Email
	private String mail;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Long getMoblino() {
		return moblino;
	}
	public void setMoblino(Long moblino) {
		this.moblino = moblino;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public AdminDTO(String name, Long moblino, String mail) {
		super();
		this.name = name;
		this.moblino = moblino;
		this.mail = mail;
	}
	public AdminDTO() {
		super();
	}
	@Override
	public String toString() {
		return "AdminDTO [name=" + name + ", moblino=" + moblino + ", mail=" + mail + "]";
	}
	
	
}
