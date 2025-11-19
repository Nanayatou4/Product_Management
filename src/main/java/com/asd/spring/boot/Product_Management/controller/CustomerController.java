package com.asd.spring.boot.Product_Management.controller;

import com.asd.spring.boot.Product_Management.entity.Customer;
import com.asd.spring.boot.Product_Management.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Customer customer_register(@RequestBody Customer customer){
        return customerService.customer_register(customer);
    }
}
