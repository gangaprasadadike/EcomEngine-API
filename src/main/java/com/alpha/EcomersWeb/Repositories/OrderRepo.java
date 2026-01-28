package com.alpha.EcomersWeb.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.EcomersWeb.Entities.Orders;
@Repository
public interface OrderRepo extends JpaRepository<Orders, Integer> {

}
