package com.asd.spring.boot.Product_Management.repository;

import com.asd.spring.boot.Product_Management.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {
}