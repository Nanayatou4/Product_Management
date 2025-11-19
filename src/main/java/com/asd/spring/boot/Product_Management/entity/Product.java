package com.asd.spring.boot.Product_Management.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "product")
public class Product {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;
  private String name;
  private String description;
  private BigDecimal price;
  private int stock;
  private String category;
  private Date createDate;
  private Date expirationDate;
  private boolean disponibilite = false;




}