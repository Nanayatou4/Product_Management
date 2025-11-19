package com.asd.spring.boot.Product_Management.repository;

import com.asd.spring.boot.Product_Management.entity.Administrator;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdministratorRepository extends JpaRepository<Administrator, Integer> {
}