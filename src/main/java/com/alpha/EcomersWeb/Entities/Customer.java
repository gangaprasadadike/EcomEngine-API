package com.alpha.EcomersWeb.Entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
public class Customer {
	 @Id
	    @GeneratedValue(strategy = GenerationType.AUTO)
	    private Integer id;

	 @Size(min = 2, max = 20)
	    private String name;
	    @Positive
	    @Min(1000000000L)
	    @Max(9999999999L)
	    private Long mobileNo;
	    @Email
	    private String mailid;

	    @OneToMany
	    private List<Address> listAddresses;
	    @OneToMany(mappedBy = "customer", fetch = FetchType.EAGER)
	    @JsonManagedReference
	    private  List<Orders> listorders;
	    
	    @OneToMany
	    private List<Product> listProducts;//carts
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
		public Long getMobileNo() {
			return mobileNo;
		}
		public void setMobileNo(Long mobileNo) {
			this.mobileNo = mobileNo;
		}
		public String getMailid() {
			return mailid;
		}
		public void setMailid(String mailid) {
			this.mailid = mailid;
		}
		public List<Address> getListAddresses() {
			return listAddresses;
		}
		public void setListAddresses(List<Address> listAddresses) {
			this.listAddresses = listAddresses;
		}
		public List<Orders> getListorders() {
			return listorders;
		}
		public void setListorders(List<Orders> listorders) {
			this.listorders = listorders;
		}
		public List<Product> getListProducts() {
			return listProducts;
		}
		public void setListProducts(List<Product> listProducts) {
			this.listProducts = listProducts;
		}
		public Customer(String name, Long mobileNo, String mailid, List<Address> listAddresses, List<Orders> listorders,
				List<Product> listProducts) {
			super();
			this.name = name;
			this.mobileNo = mobileNo;
			this.mailid = mailid;
			this.listAddresses = listAddresses;
			this.listorders = listorders;
			this.listProducts = listProducts;
		}
		public Customer() {
			super();
		}
	    
	    
}
