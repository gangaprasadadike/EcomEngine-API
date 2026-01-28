package com.alpha.EcomersWeb.Entities;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Positive;
@Entity
public class Orders {
	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

	 @OneToMany
	    private List<Product> listproduct;

	    @ManyToOne
	    @JoinColumn(name = "customer_id")
	    @JsonBackReference
	    private Customer customer;

	    @ManyToOne
	    @JoinColumn(name = "carrier_id")
	    @JsonIgnore
	    private Carriers carriers;
	    
    private String orderStatus;
    
    private LocalDate date;
    
    @ManyToOne
    private Address pickuplocation;

    @ManyToOne
    private Address deliveryLocation;
    
    private LocalDate expectedDeliveryDate;
	@Positive
    private Double totalprice;
// to get OTP
    private Integer OTP;
    
    
    
    //---------------------
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public List<Product> getListproduct() {
		return listproduct;
	}
	public void setListproduct(List<Product> listproduct) {
		this.listproduct = listproduct;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public Carriers getCarriers() {
		return carriers;
	}
	public void setCarriers(Carriers carriers) {
		this.carriers = carriers;
	}
	public String getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}

	
	public Address getPickuplocation() {
		return pickuplocation;
	}
	public void setPickuplocation(Address pickuplocation) {
		this.pickuplocation = pickuplocation;
	}
	public LocalDate getExpectedDeliveryDate() {
		return expectedDeliveryDate;
	}
	public void setExpectedDeliveryDate(LocalDate expectedDeliveryDate) {
		this.expectedDeliveryDate = expectedDeliveryDate;
	}
	public Double getTotalprice() {
		return totalprice;
	}
	public void setTotalprice(Double totalprice) {
		this.totalprice = totalprice;
	}
	
	

	public Integer getOTP() {
		return OTP;
	}
	public void setOTP(Integer oTP) {
		OTP = oTP;
	}
	
	
	
	public Address getDeliveryLocation() {
		return deliveryLocation;
	}
	public void setDeliveryLocation(Address deliveryLocation) {
		this.deliveryLocation = deliveryLocation;
	}
	
	
	public Orders(List<Product> listproduct, Customer customer, Carriers carriers, String orderStatus, LocalDate date,
			Address pickuplocation, Address deliveryLocation, LocalDate expectedDeliveryDate, Double totalprice) {
		super();
		this.listproduct = listproduct;
		this.customer = customer;
		this.carriers = carriers;
		this.orderStatus = orderStatus;
		this.date = date;
		this.pickuplocation = pickuplocation;
		this.deliveryLocation = deliveryLocation;
		this.expectedDeliveryDate = expectedDeliveryDate;
		this.totalprice = totalprice;
	}
	public Orders() {
		super();
	}
	
 
	
	
		
	
	
	
	
}
