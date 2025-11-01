package com.example.demo.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Customer;
import com.example.demo.model.ResponseMessage;
import com.example.demo.service.CustomerService;
import com.example.demo.utility.Constants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
public class CustomerController {
	
	@Autowired CustomerService customerService;
	

	 @Operation(summary = "Create User Customers",description = "e commerece online books store  register the users")
	    @ApiResponses({
	     @ApiResponse(responseCode = "201",description = "user register successfully"),
	     @ApiResponse(responseCode = "400",description = "user register failure"),
	     @ApiResponse(responseCode = "500",description = "Internal server error")
	     })
	@PostMapping("/custmersave")
	public ResponseEntity<ResponseMessage> createCustomers(@RequestBody Customer customer) {
	   
		try {
		if(customer.getEmail()==null || customer.getEmail().isEmpty() || customer.getName() ==null || customer.getName().isEmpty()) {
			
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "email and name cannot be empty"));
		}
	  
		Customer insertCustomers = customerService.insertCustomers(customer);
		
		if(insertCustomers!=null) {
	       return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "custmer save successfully", insertCustomers));
		} else {
			 return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "custmer Failed", insertCustomers));
  
	       }

		 }catch (Exception e) {
			 return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
	}
	 
	    @PutMapping("/custmerupadte")
		public ResponseEntity<ResponseMessage> customerUpdates(@RequestBody Customer customer) {
		   
			try {
			if(customer.getEmail()==null || customer.getEmail().isEmpty() || customer.getName() ==null || customer.getName().isEmpty()) {
				
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "email and name cannot be empty"));
			}
			if(customer.getId()==null) {
			
			Customer insertCustomers = customerService.UpdatessCustomers(customer);
		       return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "customer update successfully", insertCustomers));
			
			 }else {
					Customer insertCustomers = customerService.insertCustomers(customer);
				       return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "customer updated successfully", insertCustomers));

			 }}catch (Exception e) {
				 return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
			}
		}
	 
	 
	    @PostMapping("/customersaveOrupdates")
		public ResponseEntity<ResponseMessage> customerORUpdates(@RequestBody Customer customer) {
		   
			try {
			if(customer.getEmail()==null || customer.getEmail().isEmpty() || customer.getName() ==null || customer.getName().isEmpty()) {
				
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "email and name cannot be empty"));
			}
			if(customer.getId()==null) {
			
			Customer createdOrUpdatessCustomers = customerService.createdOrUpdatessCustomers(customer);
		       return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "custmer saved successfully", createdOrUpdatessCustomers));
			
			 }else {
				 Customer createdOrUpdatessCustomers = customerService.createdOrUpdatessCustomers(customer);
				       return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "custmer updated successfully", createdOrUpdatessCustomers));

			 }}catch (Exception e) {
				 return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
			}
		}
	 
	        @GetMapping("/getByCustmerId/{id}")
	  		public ResponseEntity<ResponseMessage> customerORUpdates(@PathVariable Long id) {
	  		   
	  			 Customer byCustomersId = customerService.getByCustomersId(id);
	  			if(byCustomersId!=null) {
	  		       return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "custmer id getting successfully", byCustomersId));
	  			
	  			 }else {
	  				 return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "custmer id getting Failed", byCustomersId));

	  			 }
	  		}
	 

	        @GetMapping("/getAllCustmers")
	  		public ResponseEntity<ResponseMessage> getAllCustomerss() {
	  		   
	  			 List<Customer> byAllCustomers = customerService.getByAllCustm();
	  			if(byAllCustomers!=null) {
	  		       return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "custmer  getting all  successfully", byAllCustomers));
	  			
	  			 }else {
	  				 return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "custmer id getting Failed", byAllCustomers));

	  			 }
	  		}  
	        
	        @GetMapping("/GetCustomersWithPagination")
	        public ResponseEntity<ResponseMessage>getCustomersWithPagination(@RequestParam int page,
	        		                                                          @RequestParam int size,
	        		                                                          @RequestParam String sortField,
	        		                                                          @RequestParam String sortOrder)
	        {
	        	Page<Customer> getcusbypagination = customerService.getcusbypagination(page,size,sortField,sortOrder);
	        	if(getcusbypagination!=null) {
		  			
		  	     	  return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "All Custemers getting with pagination successfully", getcusbypagination));
		  		    }
	        	else { 
		  		    	
		  		    	return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "All Custemers getting  pagination Failure", getcusbypagination));
		  		    	
		  		    }
		  			
		  			}
				
				
				
				
	        }
