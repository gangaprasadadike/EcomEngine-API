package com.alpha.EcomersWeb.Entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
public class Carriers {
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
		@Positive
	    private Integer capacity;

	    @OneToMany(mappedBy = "carriers")
	    @JsonIgnore
	    private List<Orders> orders;

	    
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

		public Integer getCapacity() {
			return capacity;
		}

		public void setCapacity(Integer capacity) {
			this.capacity = capacity;
		}

		public List<Orders> getOrders() {
			return orders;
		}

		public void setOrders(List<Orders> orders) {
			this.orders = orders;
		}

		public Carriers(String name, Long mobileNo, String mailid, Integer capacity, List<Orders> orders) {
			super();
			this.name = name;
			this.mobileNo = mobileNo;
			this.mailid = mailid;
			this.capacity = capacity;
			this.orders = orders;
		}

		public Carriers() {
			super();
		}

		

		

}
