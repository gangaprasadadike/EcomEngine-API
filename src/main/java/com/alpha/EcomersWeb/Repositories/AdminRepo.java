package com.alpha.EcomersWeb.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.EcomersWeb.Entities.Admin;

@Repository
public interface AdminRepo extends JpaRepository<Admin, Integer>{

	

	 Admin findByMoblieNo(Long mobileno);

	

}
