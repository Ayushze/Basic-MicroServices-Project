package com.msproject2.service;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

import com.msproject2.dao.OrderRepository;
import com.msproject2.model.Order;

public class OrderService {
	
	@Value("${customer.service.url}")
    private String customerServiceUrl;
	
	private final OrderRepository orderRepository;
	private final RestClient restClien;
	

	
	public OrderService(OrderRepository orderRepository, RestClient restClien) {
		this.orderRepository = orderRepository;
		this.restClien = restClien;
	}
	
	public Order create(Order order) {
        // Validate customer via Customer Service
		RestClient restClient = RestClient.create("http://customer-service");
		Customer customer = restClient.get()
		    .uri("/customers/{id}", id)
		    .retrieve()
		    .body(Customer.class);

        if (customer == null) {
            throw new RuntimeException("Customer not found");
        }
        return repo.save(order);
    }
	
	public Page<Order> getAllByfields(int page, int size, String sortby, String direction, String keyword){
		Sort sort = direction.equalsIgnoreCase(sortby) ? Sort.by("desc").descending() : Sort.by("asc").ascending();
		Pageable pageable = PageRequest.of(page, size, sort);
		return orderRepository.findAllByFields(keyword, pageable);
	}

}
