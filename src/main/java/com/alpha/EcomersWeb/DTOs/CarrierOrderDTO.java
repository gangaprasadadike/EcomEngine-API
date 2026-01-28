package com.alpha.EcomersWeb.DTOs;



import com.alpha.EcomersWeb.Entities.Address;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class CarrierOrderDTO {
private Integer id;
@Size(min = 2, max = 20)
private  String Customername;
@Positive
@Min(1000000000L)
@Max(9999999999L)
private Long customermobileno;
@Size(min = 3)
private Address  pickuplocation;
@Size(min = 3)
private Address deliverylocation;
public Integer getId() {
	return id;
}
public void setId(Integer id) {
	this.id = id;
}
public String getCustomername() {
	return Customername;
}
public void setCustomername(String customername) {
	Customername = customername;
}
public Long getCustomermobileno() {
	return customermobileno;
}
public void setCustomermobileno(Long customermobileno) {
	this.customermobileno = customermobileno;
}
public Address getPickuplocation() {
	return pickuplocation;
}
public void setPickuplocation(Address pickuplocation) {
	this.pickuplocation = pickuplocation;
}
public Address getDeliverylocation() {
	return deliverylocation;
}
public void setDeliverylocation(Address deliverylocation) {
	this.deliverylocation = deliverylocation;
}
public CarrierOrderDTO(Integer id, String customername, Long customermobileno, Address pickuplocation,
		Address deliverylocation) {
	super();
	this.id = id;
	Customername = customername;
	this.customermobileno = customermobileno;
	this.pickuplocation = pickuplocation;
	this.deliverylocation = deliverylocation;
}
public CarrierOrderDTO() {
	super();
}

}
