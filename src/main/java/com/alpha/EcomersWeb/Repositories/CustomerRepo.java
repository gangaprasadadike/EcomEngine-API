package com.alpha.EcomersWeb.Repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.EcomersWeb.Entities.Customer;
@Repository
public interface CustomerRepo extends JpaRepository<Customer,Integer> {

public	Customer findByMobileNo(Long mobileno);



	
}
