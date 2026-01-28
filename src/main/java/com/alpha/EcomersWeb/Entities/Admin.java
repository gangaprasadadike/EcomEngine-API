package com.alpha.EcomersWeb.Entities;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
public class Admin {
	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	@Size(min = 2, max = 20)
	private String name;
	@Positive
	@Min(1000000000L)
	@Max(9999999999L)
	private Long moblieNo;
	@Email
	private String mail;
	
	 @OneToMany(mappedBy = "admin",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Address> address;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getMoblieNo() {
		return moblieNo;
	}

	public void setMoblieNo(Long moblieNo) {
		this.moblieNo = moblieNo;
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

	public Admin(String name, Long moblieNo, String mail, List<Address> address) {
		super();
		this.name = name;
		this.moblieNo = moblieNo;
		this.mail = mail;
		this.address = address;
	}

	public Admin() {
		super();
	}

	
	
	

}
