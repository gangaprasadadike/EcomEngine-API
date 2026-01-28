package com.alpha.EcomersWeb.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.EcomersWeb.Entities.Carriers;

public interface CarriersRepo extends JpaRepository<Carriers, Integer> {

	public Optional<Carriers> findByMobileNo(Long mobileno);

}
