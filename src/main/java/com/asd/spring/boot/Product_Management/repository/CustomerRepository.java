package com.asd.spring.boot.Product_Management.repository;

import com.asd.spring.boot.Product_Management.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}