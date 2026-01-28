package com.alpha.EcomersWeb.Services;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.EcomersWeb.Entities.Address;
import com.alpha.EcomersWeb.Entities.Admin;
import com.alpha.EcomersWeb.ExceptionHandler.AddressNotFountException;
import com.alpha.EcomersWeb.ExceptionHandler.AdminNotFoundException;
import com.alpha.EcomersWeb.ExceptionHandler.ResponceStructure;
import com.alpha.EcomersWeb.Repositories.AddressRepo;
import com.alpha.EcomersWeb.Repositories.AdminRepo;

@Service
public class AddressService {
	@Autowired
	private AdminRepo adminRepo;
	
	@Autowired
	private AddressRepo addressRepo;
	
	public ResponceStructure<Address> addnewAddress(Long adminMobile, Address addressBody) {

	    Admin admin = adminRepo.findByMoblieNo(adminMobile);
	    if (admin == null) {
	        throw new AdminNotFoundException();
	    }

	    // set relation
	    addressBody.setAdmin(admin);

	    //  SAVE ADDRESS FIRST
	    Address savedAddress = addressRepo.save(addressBody);

	    // add to admin list
	    admin.getAddress().add(savedAddress);

	    // save admin
	    adminRepo.save(admin);

	    ResponceStructure<Address> rs = new ResponceStructure<>();
	    rs.setStatuscode(HttpStatus.CREATED.value());
	    rs.setMessage("Address added successfully");
	    rs.setData(savedAddress);

	    return rs;
	}


	public ResponceStructure<Admin> updateAddres(Long mobileno, Integer id) {

		  Admin admin = adminRepo.findByMoblieNo(mobileno);
		    if (admin == null) {
		        throw new AdminNotFoundException();
		    }
		    List<Address> addressList = admin.getAddress();

		    if (addressList == null || addressList.isEmpty()) {
		        throw new AddressNotFountException();
		    }
		    boolean removed = addressList.removeIf(address -> address.getId().equals(id));

		    if (!removed) {
		        throw new AddressNotFountException();
		    }
		    adminRepo.save(admin);

		    ResponceStructure<Admin> rs = new ResponceStructure<>();
		    rs.setStatuscode(HttpStatus.OK.value());
		    rs.setMessage("Address deleted successfully");
		    rs.setData(admin);

		    return rs;
	}
}
