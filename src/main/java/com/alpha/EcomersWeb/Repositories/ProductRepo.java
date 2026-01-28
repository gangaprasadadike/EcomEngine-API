package com.alpha.EcomersWeb.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.EcomersWeb.Entities.Product;

public interface ProductRepo extends JpaRepository<Product, Integer>{

	public List<Product> findByAvailablestatus(String availablestatus);

}
