package com.alpha.EcomersWeb.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.EcomersWeb.DTOs.AdminDTO;
import com.alpha.EcomersWeb.DTOs.CarriedDTO;
import com.alpha.EcomersWeb.DTOs.CarrierOrderDTO;
import com.alpha.EcomersWeb.DTOs.RegistrationCustomerDTO;
import com.alpha.EcomersWeb.DTOs.SaveProductDTO;
import com.alpha.EcomersWeb.Entities.Address;
import com.alpha.EcomersWeb.Entities.Admin;
import com.alpha.EcomersWeb.Entities.Carriers;
import com.alpha.EcomersWeb.Entities.Customer;
import com.alpha.EcomersWeb.Entities.Orders;
import com.alpha.EcomersWeb.Entities.Product;
import com.alpha.EcomersWeb.ExceptionHandler.ResponceStructure;
import com.alpha.EcomersWeb.Services.AddressService;
import com.alpha.EcomersWeb.Services.AdminService;
import com.alpha.EcomersWeb.Services.CarriersService;
import com.alpha.EcomersWeb.Services.CustomerService;
import com.alpha.EcomersWeb.Services.ProductService;

import jakarta.validation.Valid;
@RestController
public class AppController {
	@Autowired
	private AdminService adminService;
	@Autowired
	private AddressService addressService;
	@Autowired
	private CarriersService carriersService;
	@Autowired
	private ProductService productService;
	@Autowired
	private CustomerService customerService;
	
//-----------------------------Saving    --------------------------------------------------
	@PostMapping("/saveAdmin")
	public ResponseEntity<ResponceStructure<Admin>> saveAdmin( @Valid @RequestBody AdminDTO adminDTO) {

	    return new ResponseEntity<>(adminService.saveAdmin(adminDTO), HttpStatus.CREATED);
	}

	
	@PostMapping("/addnewAddress")
	public ResponseEntity<ResponceStructure<Address>> addnewAddress(@Valid @RequestParam Long adminmobline,@Valid @RequestBody Address addressBody) {

	    return new ResponseEntity<>(addressService.addnewAddress(adminmobline, addressBody),HttpStatus.CREATED);
	}

	
	@PostMapping("/saveCarriers")
	public ResponseEntity<ResponceStructure<Carriers>> saveCarriers(@Valid @RequestBody CarriedDTO carriedDTO) {

	    return new ResponseEntity<>(
	            carriersService.saveCarriers(carriedDTO),
	            HttpStatus.CREATED
	    );
	}

	//-----------------------------Delete Admin --------------------------------------------------

	@PostMapping("/deleteAdmin")
	public ResponseEntity<ResponceStructure<Admin>> deleteAdmin(@Valid @RequestParam Long mobileno) {

	    return new ResponseEntity<>(
	            adminService.deleteAdmin(mobileno),
	            HttpStatus.OK
	    );
	}

	//-----------------------------Update-- Admin --------------------------------------------------
	@PostMapping("/updateAddres")
	public ResponseEntity<ResponceStructure<Admin>> updateAddres( @Valid @RequestParam Long mobileno,  @RequestParam Integer id) {

	    return ResponseEntity.ok( addressService.updateAddres(mobileno, id) );
	}

//---------------------------FindCarriers----------------------------
  
	@GetMapping("/findCarrier")
	public ResponseEntity<ResponceStructure<Carriers>> findCarrier(@Valid @RequestParam Long mobileno) {

	    return ResponseEntity.ok(
	            carriersService.findCarrier(mobileno)
	    );
	}


  
  //------------------------------DeleteCarrier----------------
  
	@PostMapping("/deleteCarrier")
	public ResponseEntity<ResponceStructure<String>> deleteCarrier(@Valid @RequestParam Long mobileno) {

	    return ResponseEntity.ok(
	            carriersService.deleteCarrier(mobileno)
	    );
	}
  //=====================================SaveProduct+++++++++++++++++++++++++++++++++++
	@PostMapping("/savenewProduct")
	public ResponseEntity<ResponceStructure<Product>> saveNewProduct(@Valid @RequestBody SaveProductDTO saveProductDTO) {

	    return ResponseEntity.status(HttpStatus.CREATED)
	            .body(productService.saveNewProduct(saveProductDTO));
	}

  //=====================================FindProduct+++++++++++++++++++++++++++++++++++

	@GetMapping("/findAllProducts")
	public ResponseEntity<ResponceStructure<List<Product>>> findAllProducts() {
	    return ResponseEntity.ok(
	            productService.findAllProducts()
	    );
	}

  
  //=====================================FindProduct+++++++++++++++++++++++++++++++++++

	@PostMapping("/updateproductAvailableStatus")
	public ResponseEntity<ResponceStructure<Product>> updateproductAvailableStatus( @RequestParam Integer id, @RequestParam String status) {

	    return ResponseEntity.ok(
	            productService.updateproductAvailableStatus(id, status)
	    );
	}

  
  
  
  //=====================================CustomerRegistration+++++++++++++++++++++++++++++++++++
	@PostMapping("/customerRegistration")
	public ResponseEntity<ResponceStructure<Customer>> customerRegistration(@Valid @RequestBody RegistrationCustomerDTO registrationCustomerDTO) {

	    return ResponseEntity.status(HttpStatus.CREATED)
	            .body(customerService.customerRegistration(registrationCustomerDTO));
	}



	//====================================customerAddAddress+++++++++++++++++++++++++++++++++++
	
	@PostMapping("/addCutomer/address")
	public ResponseEntity<ResponceStructure<Address>> customerAddAddress( @Valid @RequestParam Long mobileNo,@Valid @RequestBody Address address) {

	    return ResponseEntity.status(HttpStatus.CREATED)
	            .body(customerService.customeraddAddress(mobileNo, address));
	}

  
	//=====================================CustomerDeleteAddress+++++++++++++++++++++++++++++++++++
	@PostMapping("/customerDeleteAddress")
	public ResponseEntity<ResponceStructure<String>> customerDeleteAddress(@Valid @RequestParam Long mobile,@RequestParam Integer addid) {

	    return ResponseEntity.ok(
	            customerService.customerDeleteAddress(mobile, addid)
	    );
	}

	
	
 //=====================================SeeAllAvailableStatus+++++++++++++++++++++++++++++++++++

	@GetMapping("/SeeAllAvailableStatus")
	public ResponseEntity<ResponceStructure<List<Product>>> seeAllAvailableStatus() {
	    return ResponseEntity.ok(
	            productService.seeAllAvailableStatus()
	    );
	}

	
//=====================================AddProductsCarts+++++++++++++++++++++++++++++++++++
	@PostMapping("/cutomer/AddProductsCarts")
	public ResponseEntity<ResponceStructure<Customer>> addProductsCarts(@Valid @RequestParam Long mobileNo, @RequestParam Integer pid) {

	    return ResponseEntity.ok(
	            customerService.addProductsCarts(mobileNo, pid)
	    );
	}

	
//=====================================-Customer--AddProductsCarts+++++++++++++++++++++++++++++++++++

	@GetMapping("/seeCartsCustomer")
	public ResponseEntity<ResponceStructure<Customer>> findCustomerWithCarts(@Valid @RequestParam Long mobileNo) {

	    return ResponseEntity.ok(
	            customerService.findCustomerWithCarts(mobileNo)
	    );
	}

//=====================================Customer- RemoveProducts From Carts+++++++++++++++++++++++++++++++++++
	@PatchMapping("/removeProductsFromCarts")
	public ResponseEntity<ResponceStructure<Customer>> removeProductsFromCarts( @Valid @RequestParam Long mobileNo, @RequestParam Integer proId) {

	    return ResponseEntity.ok(
	            customerService.removeProductsFromCarts(mobileNo, proId)
	    );
	}

	
//================================CustomerPlaceOrder-----------------------------------------
	
	@PostMapping("/placeOrderCustomer")
	public ResponseEntity<ResponceStructure<Orders>> placeOrderCustomer(@Valid @RequestParam Long mobileNo,@RequestParam Integer deliveryAddId) {

	    return ResponseEntity.status(HttpStatus.CREATED)
	            .body(customerService.placeOrderCustomer(mobileNo, deliveryAddId));
	}

//================================Assigning the Carrier to the product-----------------------------------------

	@PostMapping("/assignCarrier")
	public ResponseEntity<ResponceStructure<Orders>> orderAssignCarrier( @RequestParam Integer orderId,@Valid @RequestParam Long carrierMobileNo, @RequestParam Integer pickupAddressId) {

	    return ResponseEntity.ok(
	            carriersService.orderAssignCarrier(orderId, carrierMobileNo, pickupAddressId)
	    );
	}

//================================ Carrier seeing Assigning the order-----------------------------------------
	
	@GetMapping("/carrier/seeAssignedOrders")
	public ResponseEntity<ResponceStructure<List<CarrierOrderDTO>>> seeAssignedOrder(@Valid @RequestParam Long carrierMobileNo) {

	    return ResponseEntity.ok(
	            carriersService.seeAssignedOrder(carrierMobileNo)
	    );
	}

//================================ Conform Delivery -----------------------------------------

	@PostMapping("/confirmDelivery")
	public ResponseEntity<ResponceStructure<Orders>> confirmDelivery( @RequestParam Integer orderId, @RequestParam Integer otp) {

	    return ResponseEntity.ok(
	            carriersService.confirmDelivery(orderId, otp)
	    );
	}

//================================seeOrdersOfCustomers -----------------------------------------


	@GetMapping("/seeOrdersOfCustomers")
	public ResponseEntity<ResponceStructure<List<Product>>> seeOrdersOfCustomers( @Valid @RequestParam Long customobileno) {

	    return ResponseEntity.ok(
	            customerService.seeOrdersOfCustomers(customobileno)
	    );
	}

	
}









