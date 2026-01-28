package com.alpha.EcomersWeb.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.EcomersWeb.Entities.Address;

import com.alpha.EcomersWeb.Entities.Carriers;

public interface AddressRepo extends JpaRepository<Address, Integer> {

	Optional<Carriers> findByAddressType(String string);

	

}
