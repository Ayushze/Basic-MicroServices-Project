package com.msproject2.controller;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.msproject2.model.Order;
import com.msproject2.service.OrderService;

@RestController
@RequestMapping("/v1")
public class OrderController {
	
	private final OrderService orderService;
	
	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}
	
	@PostMapping
    public Order create(@RequestBody Order order) {
        return orderService.create(order);
    }
	
	@GetMapping("/getAllOrderByFields")
	public Page<Order> getAllOrderByFields(int page, int size, String sortBy, String direction, String keyword){
		return orderService.getAllByfields(page, size, sortBy, direction, keyword);
	}
}
