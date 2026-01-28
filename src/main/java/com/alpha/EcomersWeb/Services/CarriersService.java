package com.alpha.EcomersWeb.Services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.EcomersWeb.DTOs.CarriedDTO;
import com.alpha.EcomersWeb.DTOs.CarrierOrderDTO;
import com.alpha.EcomersWeb.Entities.Address;
import com.alpha.EcomersWeb.Entities.Carriers;
import com.alpha.EcomersWeb.Entities.Orders;
import com.alpha.EcomersWeb.ExceptionHandler.AddressNotFountException;
import com.alpha.EcomersWeb.ExceptionHandler.CarrerNotFoundException;
import com.alpha.EcomersWeb.ExceptionHandler.CarrierCapacityFilled;
import com.alpha.EcomersWeb.ExceptionHandler.InvalidOtpException;
import com.alpha.EcomersWeb.ExceptionHandler.OrderNotFoundException;
import com.alpha.EcomersWeb.ExceptionHandler.ResponceStructure;
import com.alpha.EcomersWeb.Repositories.AddressRepo;
import com.alpha.EcomersWeb.Repositories.CarriersRepo;

import com.alpha.EcomersWeb.Repositories.OrderRepo;

@Service
public class CarriersService {
	
	@Autowired
	private CarriersRepo carriersRepo;
	
	@Autowired
	private OrderRepo orderRepo;
	

	@Autowired
	private AddressRepo addressRepo;
	

	public ResponceStructure<Carriers> saveCarriers(CarriedDTO carriedDTO) {
		
		Carriers carriers=new Carriers();
		carriers.setMobileNo(carriedDTO.getMobno());
		carriers.setName(carriedDTO.getName());
		carriers.setMailid(carriedDTO.getMail());
		carriers.setCapacity(5);
		Carriers saveCarriers=	carriersRepo.save(carriers);
		
		ResponceStructure<Carriers> rs = new ResponceStructure<>();
	    rs.setStatuscode(HttpStatus.CREATED.value());
	    rs.setMessage("Carriers added successfully");
	    rs.setData(saveCarriers);

	    return rs;
		
	}
	

	public ResponceStructure<Carriers> findCarrier(Long mobileno) {
		// TODO Auto-generated method stub
		Carriers carriers=carriersRepo.findByMobileNo(mobileno).orElseThrow(()->new CarrerNotFoundException());
		
	     ResponceStructure<Carriers> rs = new ResponceStructure<>();
	        rs.setStatuscode(200);
	        rs.setMessage("Carrier found successfully");
	        rs.setData(carriers);

	        return rs;
		
	}


	public ResponceStructure<String> deleteCarrier(Long mobileno) {

	    Carriers carriers = carriersRepo.findByMobileNo(mobileno)
	            .orElseThrow(() -> new CarrerNotFoundException());

	    carriersRepo.delete(carriers);

	    ResponceStructure<String> rs = new ResponceStructure<>();
	    rs.setStatuscode(HttpStatus.OK.value());
	    rs.setMessage("Carrier deleted successfully");
	    rs.setData("Deleted carrier with mobile no: " + mobileno);

	    return rs;
	}


	public ResponceStructure<Orders> orderAssignCarrier(Integer orderid, Long carriermobileno, Integer pickupaddrerid) {

	    Orders orders = orderRepo.findById(orderid)
	            .orElseThrow(() -> new OrderNotFoundException());

	    Carriers carriers = carriersRepo.findByMobileNo(carriermobileno)
	            .orElseThrow(() -> new CarrerNotFoundException());

	    Address address=addressRepo.findById(pickupaddrerid).orElseThrow(() -> new AddressNotFountException());
	    //  correct capacity check
	    if (carriers.getCapacity() <= 0) {
	        throw new CarrierCapacityFilled();
	    }

	    //  set relationship BOTH sides
	    orders.setCarriers(carriers);
	    
	    orders.setPickuplocation(address);
	    
	    carriers.getOrders().add(orders);

	    //  update fields
	    orders.setOrderStatus("CONFIRMED");
	    
	    carriers.setCapacity(carriers.getCapacity() - 1);

	    
	    //  save owning side first
	    orderRepo.save(orders);
	    carriersRepo.save(carriers);

	    ResponceStructure<Orders> rs = new ResponceStructure<>();
	    rs.setStatuscode(HttpStatus.OK.value());
	    rs.setMessage("Carrier assigned to order successfully");
	    rs.setData(orders);

	    return rs;
	}



	public ResponceStructure<List<CarrierOrderDTO>> seeAssignedOrder(Long carriermobno) {

	    Carriers carriers = carriersRepo.findByMobileNo(carriermobno)
	            .orElseThrow(() -> new CarrerNotFoundException());

	    List<CarrierOrderDTO> carrierOrderList = new ArrayList<>();

	    List<Orders> ordersList = carriers.getOrders(); // assuming mapping exists

	    for (Orders o : ordersList) {

	        if ("CONFIRMED".equals(o.getOrderStatus())) {

	            CarrierOrderDTO cad = new CarrierOrderDTO();
	            cad.setId(o.getId());
	            cad.setCustomername(o.getCustomer().getName());
	            cad.setCustomermobileno(o.getCustomer().getMobileNo());
	            cad.setDeliverylocation(o.getDeliveryLocation());
	            cad.setPickuplocation(o.getPickuplocation());

	            carrierOrderList.add(cad);
	        }
	    }

	    ResponceStructure<List<CarrierOrderDTO>> response = new ResponceStructure<>();
	    response.setStatuscode(HttpStatus.OK.value());
	    response.setMessage("Assigned orders fetched successfully");
	    response.setData(carrierOrderList);

	    return response;
	}



	public ResponceStructure<Orders> confirmDelivery(Integer orderid, Integer otp) {

	    Orders orders = orderRepo.findById(orderid)
	            .orElseThrow(() -> new OrderNotFoundException());

	    if (!orders.getOTP().equals(otp)) {
	        throw new InvalidOtpException();
	    }

	    orders.setOrderStatus("DELIVERED");
	    Orders updatedOrder = orderRepo.save(orders);

	    ResponceStructure<Orders> response = new ResponceStructure<>();
	    response.setStatuscode(HttpStatus.OK.value());
	    response.setMessage("Order delivered successfully");
	    response.setData(updatedOrder);

	    return response;
	}




	
}
