package com.asd.spring.boot.Product_Management.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Customer extends User {

    private String firstName;
    private String lastName;
    private String address;
    private String phone;


}