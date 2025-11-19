package com.asd.spring.boot.Product_Management.service;

import com.asd.spring.boot.Product_Management.RoleType;
import com.asd.spring.boot.Product_Management.entity.Customer;
import com.asd.spring.boot.Product_Management.entity.User;
import com.asd.spring.boot.Product_Management.repository.CustomerRepository;
import com.asd.spring.boot.Product_Management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public Customer customer_register(Customer customer){
        Optional<User> c = userRepository.findByEmail(customer.getEmail());
        if(c.isPresent()){
            throw new RuntimeException("This email already exists");
        }
        customer.setPassword(passwordEncoder.encode(customer.getPassword()));
        customer.setRole(RoleType.CUSTOMER);
        return customerRepository.save(customer);
    }
}
