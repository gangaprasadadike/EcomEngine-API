package com.alpha.EcomersWeb.Services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.EcomersWeb.DTOs.SaveProductDTO;
import com.alpha.EcomersWeb.Entities.Product;
import com.alpha.EcomersWeb.ExceptionHandler.ProductNotFoundException;
import com.alpha.EcomersWeb.ExceptionHandler.ResponceStructure;
import com.alpha.EcomersWeb.Repositories.ProductRepo;

@Service
public class ProductService {
@Autowired
	private ProductRepo productRepo;

public ResponceStructure<Product> saveNewProduct(SaveProductDTO saveProductDTO) {
	// TODO Auto-generated method stub
	Product product=new Product();
	product.setName(saveProductDTO.getName());
	product.setQuantity(saveProductDTO.getQuantity());
	product.setCategory(saveProductDTO.getCatagory());
	product.setPriceperunit(saveProductDTO.getPriceperunit());
	product.setBrandName(saveProductDTO.getBrandname());
	product.setDiscription(saveProductDTO.getDiscription());
	product.setAvailablestatus("AVAILABLE");
	 Product p=  productRepo.save(product);
	 
	 ResponceStructure<Product> rs = new ResponceStructure<>();
	    rs.setStatuscode(HttpStatus.CREATED.value());
	    rs.setMessage("Admin added successfully");
	    rs.setData(p);

	    return rs;
}

public ResponceStructure<List<Product>> findAllProducts() {

    List<Product> products = productRepo.findAll();

    ResponceStructure<List<Product>> rs = new ResponceStructure<>();
    rs.setStatuscode(200);
    rs.setMessage("All products fetched successfully");
    rs.setData(products);

    return rs;
	
}



public ResponceStructure<Product> updateproductAvailableStatus(Integer id, String status) {
	   Product product = productRepo.findById(id)
	            .orElseThrow(() -> new ProductNotFoundException());	
	   product.setAvailablestatus(status);
	    Product updatedProduct = productRepo.save(product);

	    ResponceStructure<Product> rs = new ResponceStructure<>();
	    rs.setStatuscode(200);
	    rs.setMessage("Product availability status updated successfully");
	    rs.setData(updatedProduct);

	    return rs;
	
}

public ResponceStructure<List<Product>> seeAllAvailableStatus() {
	// TODO Auto-generated method stub
    List<Product> products = productRepo.findByAvailablestatus("AVAILABLE");
    if (products == null || products.isEmpty()) {
        throw new ProductNotFoundException();
    }
    ResponceStructure<List<Product>> rs = new ResponceStructure<>();
    rs.setStatuscode(200);
    rs.setMessage("Available products fetched successfully");
    rs.setData(products);
    return rs;
}


	
}
