package com.asd.spring.boot.Product_Management.controller;

import com.asd.spring.boot.Product_Management.entity.Trader;
import com.asd.spring.boot.Product_Management.service.TraderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("trader")
public class TraderController {

    @Autowired
    private TraderService traderService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Trader trader_register(@RequestBody Trader trader){
        return traderService.trader_register(trader);
    }
}
