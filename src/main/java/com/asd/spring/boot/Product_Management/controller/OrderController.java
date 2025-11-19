package com.asd.spring.boot.Product_Management.controller;


import com.asd.spring.boot.Product_Management.dto.OrderRequestDTO;
import com.asd.spring.boot.Product_Management.entity.Order;
import com.asd.spring.boot.Product_Management.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/products")
    @ResponseStatus(HttpStatus.CREATED)
    public Order createOrder(@RequestBody OrderRequestDTO orderRequestDTO) {
        return orderService.order(orderRequestDTO.getOrder(), orderRequestDTO.getCustomerId(),
                orderRequestDTO.getProductId(), orderRequestDTO.getQuantity());
    }

    @PostMapping("/treat/{orderId}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Order treatOrder(@PathVariable Integer orderId) {
        return orderService.order_treatement(orderId);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Order> getOrders(){
        return orderService.getOrders();
    }

    @GetMapping("/accept")
    @ResponseStatus(HttpStatus.OK)
    public List<Order> acceptOrders(){
        return orderService.getAcceptedOrders();
    }

    @GetMapping("/reject")
    @ResponseStatus(HttpStatus.OK)
    public List<Order> rejectOrders(){
        return orderService.getRejectedOrders();
    }

    @GetMapping("/pending")
    @ResponseStatus(HttpStatus.OK)
    public List<Order> pendingOrders(){
        return orderService.getPendingOrders();
    }

    @GetMapping("/byCustomer/{customerId}")
    @ResponseStatus(HttpStatus.OK)
    public List<Order> getOrdersByCustomerId(@PathVariable Integer customerId){
        return orderService.getOrdersByCustomerId(customerId);
    }


}
