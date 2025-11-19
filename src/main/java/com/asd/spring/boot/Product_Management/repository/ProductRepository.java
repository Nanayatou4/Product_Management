package com.asd.spring.boot.Product_Management.repository;

import com.asd.spring.boot.Product_Management.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    Optional<Product> findByName(String name);

    @Query("FROM Product p WHERE p.price <= :price")
    List<Product> getProductsByPrice(BigDecimal price);

    @Query("FROM Product p WHERE p.category = :category")
    List<Product> getProductsByCategory(String category);

}