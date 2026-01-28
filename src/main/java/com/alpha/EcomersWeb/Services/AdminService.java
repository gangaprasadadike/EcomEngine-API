package com.alpha.EcomersWeb.Services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.EcomersWeb.DTOs.AdminDTO;
import com.alpha.EcomersWeb.Entities.Address;
import com.alpha.EcomersWeb.Entities.Admin;
import com.alpha.EcomersWeb.ExceptionHandler.AdminNotFoundException;
import com.alpha.EcomersWeb.ExceptionHandler.ResponceStructure;
import com.alpha.EcomersWeb.Repositories.AdminRepo;

@Service
public class AdminService {

	@Autowired
	private AdminRepo adminRepo;
	
	
	
	
	public ResponceStructure<Admin> saveAdmin(AdminDTO adminDTO) {

	    Admin admin = new Admin();
	    admin.setMoblieNo(adminDTO.getMoblino());
	    admin.setName(adminDTO.getName());
	    admin.setMail(adminDTO.getMail());

	    Admin savedAdmin = adminRepo.save(admin); // ✅ save only once

	    ResponceStructure<Admin> rs = new ResponceStructure<>();
	    rs.setStatuscode(HttpStatus.CREATED.value());
	    rs.setMessage("Admin added successfully");
	    rs.setData(savedAdmin);

	    return rs;
	}




	public ResponceStructure<Address> addnewAddress(Long adminMobile, Address addressBody) {

	    Admin admin = adminRepo.findByMoblieNo(adminMobile);

	    if (admin == null) {
	        throw new AdminNotFoundException();
	    }

	    addressBody.setAdmin(admin);     // child → parent
	    admin.getAddress().add(addressBody); // parent → child

	    adminRepo.save(admin); // ONLY save parent

	    ResponceStructure<Address> rs = new ResponceStructure<>();
	    rs.setStatuscode(HttpStatus.CREATED.value());
	    rs.setMessage("Address added successfully");
	    rs.setData(addressBody);

	    return rs;
	}


	
	public ResponceStructure<Admin> deleteAdmin(Long mobileno) {

	    Admin admin = adminRepo.findByMoblieNo(mobileno);

	    if (admin == null) {
	        throw new AdminNotFoundException();
	    }

	    adminRepo.delete(admin); // addresses auto-deleted

	    ResponceStructure<Admin> rs = new ResponceStructure<>();
	    rs.setStatuscode(HttpStatus.OK.value());
	    rs.setMessage("Admin and addresses deleted successfully");
	    rs.setData(admin);

	    return rs;
	}





	
	
	
	

	
}
