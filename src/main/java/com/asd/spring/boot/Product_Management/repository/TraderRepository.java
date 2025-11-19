package com.asd.spring.boot.Product_Management.repository;

import com.asd.spring.boot.Product_Management.entity.Trader;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TraderRepository extends JpaRepository<Trader, Integer> {
}