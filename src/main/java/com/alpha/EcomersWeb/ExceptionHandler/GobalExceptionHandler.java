package com.alpha.EcomersWeb.ExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GobalExceptionHandler {

    @ExceptionHandler(AdminNotFoundException.class)
    public ResponseEntity<ResponceStructure<String>> adminNotFound(AdminNotFoundException ex) {

        ResponceStructure<String> rs = new ResponceStructure<>();
        rs.setStatuscode(HttpStatus.NOT_FOUND.value());
        rs.setMessage("Admin Not Found");
        rs.setData(ex.getMessage());

        return new ResponseEntity<>(rs, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(AddressNotFountException.class)
	public ResponseEntity<ResponceStructure<String>> addressNotFoundException() {
		
		 ResponceStructure<String>rs=new ResponceStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("ADDRESS NOT FOUND");
		rs.setData("ADDRESS NOT FOUND");
		return new ResponseEntity<ResponceStructure<String>>(rs,HttpStatus.NOT_FOUND);
        }
    
    @ExceptionHandler(CarrerNotFoundException.class)
   	public ResponseEntity<ResponceStructure<String>> carriersNotFoundException() {
   		
   		 ResponceStructure<String>rs=new ResponceStructure<String>();
   		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
   		rs.setMessage("CARRIERS NOT FOUND");
   		rs.setData("CARRIERS NOT FOUND");
   		return new ResponseEntity<ResponceStructure<String>>(rs,HttpStatus.NOT_FOUND);
           }
    @ExceptionHandler(ProductNotFoundException.class)
   	public ResponseEntity<ResponceStructure<String>> productNotFoundException() {
   		
   		 ResponceStructure<String>rs=new ResponceStructure<String>();
   		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
   		rs.setMessage("PRODUCT NOT FOUND");
   		rs.setData("PRODUCT NOT FOUND");
   		return new ResponseEntity<ResponceStructure<String>>(rs,HttpStatus.NOT_FOUND);
           }
    
    @ExceptionHandler(CustomerNotFoundException.class)
   	public ResponseEntity<ResponceStructure<String>> customerNotFoundException() {
   		
   		 ResponceStructure<String>rs=new ResponceStructure<String>();
   		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
   		rs.setMessage("CUSTOMER NOT FOUND");
   		rs.setData("CUSTOMER NOT FOUND");
   		return new ResponseEntity<ResponceStructure<String>>(rs,HttpStatus.NOT_FOUND);
           }
    
    @ExceptionHandler(OrderNotFoundException.class)
   	public ResponseEntity<ResponceStructure<String>> orderNotFoundException() {
   		
   		 ResponceStructure<String>rs=new ResponceStructure<String>();
   		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
   		rs.setMessage("ORDER NOT FOUND");
   		rs.setData("ORDER NOT FOUND");
   		return new ResponseEntity<ResponceStructure<String>>(rs,HttpStatus.NOT_FOUND);
           }
   
    
    @ExceptionHandler(InvalidOtpException.class)
   	public ResponseEntity<ResponceStructure<String>> otpNotFoundException() {
   		
   		 ResponceStructure<String>rs=new ResponceStructure<String>();
   		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
   		rs.setMessage("OTP NOT MATCHED");
   		rs.setData(" INVALID OTP");
   		return new ResponseEntity<ResponceStructure<String>>(rs,HttpStatus.NOT_FOUND);
           }
   
    @ExceptionHandler(CarrierCapacityFilled.class)
   	public ResponseEntity<ResponceStructure<String>> carrierCapacityFilled() {
   		
   		 ResponceStructure<String>rs=new ResponceStructure<String>();
   		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
   		rs.setMessage("CAPACITY IS FULLED");
   		rs.setData(" NO SPACE TO CARRY");
   		return new ResponseEntity<ResponceStructure<String>>(rs,HttpStatus.NOT_FOUND);
           }
    
}
