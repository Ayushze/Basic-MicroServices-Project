package com.msproject2.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.msproject2.model.Order;

public interface OrderRepository extends JpaRepository<Order, Integer> {
	
	Page<Order> findAllByFields(String keyword, Pageable pageable);
}
