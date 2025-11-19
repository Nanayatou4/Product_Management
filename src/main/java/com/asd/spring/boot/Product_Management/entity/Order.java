package com.asd.spring.boot.Product_Management.entity;

import com.asd.spring.boot.Product_Management.StatutCommande;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "commande")
public class Order {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;
  private Date commandeDate;

  @Enumerated(EnumType.STRING)
  private StatutCommande commandeStatut;
  private Date deliveryDate;



  @ManyToOne(cascade = CascadeType.ALL)
  private Customer customer;

  @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
  private List<OrderItem> orderItems;



}