package com.msproject1.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.msproject1.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
	Page<Customer> findAllCustomersByFeilds(String keyword, Pageable pageable);
}
