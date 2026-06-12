package com.msproject1.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.msproject1.model.Customer;
import com.msproject1.service.CustomerService;

@RestController
@RequestMapping("/v1")
public class CustomerController {
	
	private final CustomerService customerService;
	
	public CustomerController(CustomerService customerService) {
		this.customerService = customerService;
	}

	@RequestMapping("/getAllCustomer")
	public Page<Customer> getAllCustomersByName(int page, int size, String sortBy, String direction, String Keyword){
		return customerService.getAllCustomerByFields(page, size, sortBy, direction, Keyword);
	}
}
