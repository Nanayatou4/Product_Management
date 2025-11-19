package com.asd.spring.boot.Product_Management.entity;

import com.asd.spring.boot.Product_Management.RoleType;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Manager extends User {

  private String firstName;
  private String lastName;
  private String phone;

  private RoleType role(){
    return RoleType.MANAGER;
  }
}