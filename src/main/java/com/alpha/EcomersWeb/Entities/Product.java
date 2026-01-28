package com.alpha.EcomersWeb.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;


@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    @Size(min = 2, max = 20)
    private String name;
    @Positive
    private Integer quantity;
    private String category;
	@Positive
    private Integer priceperunit;
	@Size(min = 2, max = 20)
    private String brandName;
    @Size(min = 2, max = 100)
    private String discription;

    // This value is NOT sent by client
    // Backend sets it automatically
    private String availablestatus;

    
   

    // ---------- Constructors ----------
    public Product() {
        super();
    }

    public Product(String name, Integer quantity, String category,
                   Integer priceperunit, String brandName, String discription) {
        super();
        this.name = name;
        this.quantity = quantity;
        this.category = category;
        this.priceperunit = priceperunit;
        this.brandName = brandName;
        this.discription = discription;
        // NO need to set availablestatus here
    }

    // ---------- Getters & Setters ----------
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

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getPriceperunit() {
        return priceperunit;
    }

    public void setPriceperunit(Integer priceperunit) {
        this.priceperunit = priceperunit;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getDiscription() {
        return discription;
    }

    public void setDiscription(String discription) {
        this.discription = discription;
    }

    public String getAvailablestatus() {
        return availablestatus;
    }

    public void setAvailablestatus(String availablestatus) {
        this.availablestatus = availablestatus;
    }
}
