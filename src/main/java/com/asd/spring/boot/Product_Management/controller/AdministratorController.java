package com.asd.spring.boot.Product_Management.controller;

import com.asd.spring.boot.Product_Management.entity.Administrator;
import com.asd.spring.boot.Product_Management.service.AdministratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("admin")
public class AdministratorController {

    @Autowired
    private AdministratorService administratorService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Administrator saveAdministrator (@RequestBody Administrator administrator){
        return administratorService.saveAdministrator(administrator);
    }

}
