package com.asd.spring.boot.Product_Management.dto;

import com.asd.spring.boot.Product_Management.entity.Order;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderRequestDTO {

    Order order;
    Integer customerId;
    Integer productId;
    int quantity;
}
