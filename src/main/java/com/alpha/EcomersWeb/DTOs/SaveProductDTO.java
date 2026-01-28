package com.alpha.EcomersWeb.DTOs;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class SaveProductDTO {
	@Size(min = 2, max = 20)
	private String name;
	@Positive
	private Integer quantity;
	private String catagory;
	@Positive
	private Integer priceperunit;
	private String brandname;
	@Size(min = 2)
    private String discription;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public String getCatagory() {
		return catagory;
	}
	public void setCatagory(String catagory) {
		this.catagory = catagory;
	}
	public Integer getPriceperunit() {
		return priceperunit;
	}
	public void setPriceperunit(Integer priceperunit) {
		this.priceperunit = priceperunit;
	}
	public String getBrandname() {
		return brandname;
	}
	public void setBrandname(String brandname) {
		this.brandname = brandname;
	}
	public String getDiscription() {
		return discription;
	}
	public void setDiscription(String discription) {
		this.discription = discription;
	}
	public SaveProductDTO(String name, Integer quantity, String catagory, Integer priceperunit, String brandname,
			String discription) {
		super();
		this.name = name;
		this.quantity = quantity;
		this.catagory = catagory;
		this.priceperunit = priceperunit;
		this.brandname = brandname;
		this.discription = discription;
	}
	public SaveProductDTO() {
		super();
	}
	

}
