package com.alpha.EcomersWeb.Services;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.EcomersWeb.DTOs.RegistrationCustomerDTO;
import com.alpha.EcomersWeb.Entities.Address;
import com.alpha.EcomersWeb.Entities.Customer;
import com.alpha.EcomersWeb.Entities.Orders;
import com.alpha.EcomersWeb.Entities.Product;
import com.alpha.EcomersWeb.ExceptionHandler.CustomerNotFoundException;
import com.alpha.EcomersWeb.ExceptionHandler.ProductNotFoundException;
import com.alpha.EcomersWeb.ExceptionHandler.ResponceStructure;
import com.alpha.EcomersWeb.Repositories.AddressRepo;
import com.alpha.EcomersWeb.Repositories.CustomerRepo;
import com.alpha.EcomersWeb.Repositories.OrderRepo;
import com.alpha.EcomersWeb.Repositories.ProductRepo;

@Service
public class CustomerService {
@Autowired
	private CustomerRepo customerRepo;

@Autowired
private AddressRepo addressRepo;

@Autowired
private ProductRepo productRepo;
@Autowired
private OrderRepo orderRepo;

public ResponceStructure<Customer> customerRegistration(RegistrationCustomerDTO registrationCustomerDTO){
	Customer customer=new Customer();
	customer.setName(registrationCustomerDTO.getName());
	customer.setMobileNo(registrationCustomerDTO.getMobileno());
	customer.setMailid(registrationCustomerDTO.getMail());
	customer.setListAddresses(registrationCustomerDTO.getAddress());
	 Customer registraionCutomer= customerRepo.save(customer);
	 
	 
		ResponceStructure<Customer> rs = new ResponceStructure<>();
	    rs.setStatuscode(HttpStatus.CREATED.value());
	    rs.setMessage("Customer added successfully");
	    rs.setData(registraionCutomer);
	    return rs;
}

public ResponceStructure<Address> customeraddAddress(Long mobileno, Address address) {
	// TODO Auto-generated method stub
	
	Customer customer=customerRepo.findByMobileNo(mobileno);
	 if (customer == null) {
         throw new RuntimeException("Customer not found with mobile number: " + mobileno);
     }
	 address.setCustomer(customer);
	 customer.getListAddresses().add(address);
	 Address savedAddress = addressRepo.save(address);

     ResponceStructure<Address> rs = new ResponceStructure<>();
     rs.setStatuscode(HttpStatus.CREATED.value());
     rs.setMessage("Address added successfully");
     rs.setData(savedAddress);

     return rs;
}




public ResponceStructure<String> customerDeleteAddress(Long mobile, Integer addid) {

    Customer customer = customerRepo.findByMobileNo(mobile);
    if (customer == null) {
        throw new RuntimeException("Customer not found");
    }

    Address address = addressRepo.findById(addid)
            .orElseThrow(() -> new RuntimeException("Address not found"));

    if (address.getCustomer() == null ||
        !address.getCustomer().getId().equals(customer.getId())) {
        throw new RuntimeException("Address does not belong to this customer");
    }

    // 🔥 Remove from customer list first
    customer.getListAddresses().remove(address);

    // 🔥 Then delete from DB
    addressRepo.delete(address);

    ResponceStructure<String> rs = new ResponceStructure<>();
    rs.setStatuscode(200);
    rs.setMessage("Address deleted successfully");
    rs.setData("Address ID " + addid + " deleted");

    return rs;
}


public ResponceStructure<Customer> addProductsCarts(Long mobileno, Integer pid) {

    Customer customer = customerRepo.findByMobileNo(mobileno);
    if (customer == null) {
        throw new CustomerNotFoundException();
    }

    Product product = productRepo.findById(pid)
            .orElseThrow(() -> new ProductNotFoundException());

    customer.getListProducts().add(product);
    
    Customer updatedCustomer = customerRepo.save(customer);

    ResponceStructure<Customer> rs = new ResponceStructure<>();
    rs.setStatuscode(200);
    rs.setMessage("Product added to cart successfully");
    rs.setData(updatedCustomer);

    return rs;
}

public ResponceStructure<Customer> findCustomerWithCarts(Long mobileno) {
	   Customer customer = customerRepo.findByMobileNo(mobileno);
	    if (customer == null) {
	        throw new CustomerNotFoundException();
	    }
    ResponceStructure<Customer> rs = new ResponceStructure<>();
    rs.setStatuscode(200);
    rs.setMessage("Customer details with cart fetched successfully");
    rs.setData(customer);

    return rs;
}

public ResponceStructure<Customer> removeProductsFromCarts(Long mobileno, Integer proid) {
	Customer customer = customerRepo.findByMobileNo(mobileno);
    if (customer == null) {
        throw new CustomerNotFoundException();
    }
	Product product=productRepo.findById(proid).orElseThrow(()->new ProductNotFoundException());
	
	customer.getListProducts().remove(product);
	customerRepo.save(customer); 
	 ResponceStructure<Customer> rs = new ResponceStructure<>();
	    rs.setStatuscode(200);
	    rs.setMessage("Removed From Carts");
	    rs.setData(customer);

	    return rs;
	
}

public ResponceStructure<Orders> placeOrderCustomer(Long mobileno, Integer deliveryAddid) {

    Customer customer = customerRepo.findByMobileNo(mobileno);
    if (customer == null) throw new RuntimeException("Customer not found");

    Address deliveryAddress = addressRepo.findById(deliveryAddid)
            .orElseThrow(() -> new RuntimeException("Address not found"));

    List<Product> carts = customer.getListProducts();
    if (carts == null || carts.isEmpty()) throw new RuntimeException("Cart is empty");

    // Create a new list for the order 
    List<Product> orderProducts = new ArrayList<>(carts);

    Orders order = new Orders();
    order.setListproduct(orderProducts);  // Use new list here
    order.setCustomer(customer);
    order.setDeliveryLocation(deliveryAddress);

    order.setOrderStatus("PENDING");
    order.setDate(LocalDate.now());
    
 // expected delivery date = after 2 days
    LocalDate expectedDate = LocalDate.now().plusDays(2);
    order.setExpectedDeliveryDate(expectedDate);
    
 //  Generate OTP
    Integer otp = (int) (Math.random() * 9000) + 1000;
    order.setOTP(otp);

    double total = orderProducts.stream().mapToDouble(Product::getPriceperunit).sum();
    order.setTotalprice(total);
    
    
    orderRepo.save(order);

    //---------------------------------------------------------------------------
    customer.getListProducts().clear();  //it used clear the Carts After Placed Order
    //---------------------------------------------------------------------------
    customer.getListorders().add(order);
    customerRepo.save(customer);

    ResponceStructure<Orders> rs = new ResponceStructure<>();
    rs.setStatuscode(201);
    rs.setMessage("Order placed successfully");
    rs.setData(order);

    return rs;
}

public ResponceStructure<List<Product>> seeOrdersOfCustomers(Long customobileno) {

	Customer customer = customerRepo.findByMobileNo(customobileno);
    if (customer == null) {
        throw new CustomerNotFoundException();
    }

    List<Product> products = new ArrayList<>();

    for (Orders order : customer.getListorders()) {
        products.addAll(order.getListproduct());
    }

    ResponceStructure<List<Product>> rs = new ResponceStructure<>();
    rs.setStatuscode(200);
    rs.setMessage("List of ordered products");
    rs.setData(products);

    return rs;
}









}
