package com.asd.spring.boot.Product_Management.controller;

import com.asd.spring.boot.Product_Management.entity.Product;
import com.asd.spring.boot.Product_Management.service.OrderService;
import com.asd.spring.boot.Product_Management.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("product")
public class ProductController {

    @Autowired
    private ProductService productService;
    @Autowired
    private OrderService orderService;

    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    public Product add_product(@RequestBody Product product){
        return productService.add_product(product);
    }

    @PutMapping("/enable")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Product enable_product(@RequestBody Product product){
        return productService.enable_product(product);
    }

    @PutMapping("/disable")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Product disable_product(@RequestBody Product product){
        return productService.disable_product(product);
    }

    @PutMapping("/update")
    @ResponseStatus(HttpStatus.CREATED)
    public Product update_product(@RequestBody Product product){
        return productService.update_product(product);
    }

    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public List<Product> getAll_products(){
       return productService.get_all_products();
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete_product(@RequestBody Product product){
        productService.delete_product(product);
    }

    @PostMapping("/byPrice")
    @ResponseStatus(HttpStatus.OK)
    public List<Product> get_products(@RequestBody BigDecimal price){
        return productService.getProductByPrice(price);
    }

    @GetMapping("/byCategory")
    @ResponseStatus(HttpStatus.OK)
    public List<Product> get_productsByCategory(@RequestParam("category") String category){
        return productService.getProductByCategory(category);
    }

    @GetMapping("/getExpired")
    @ResponseStatus(HttpStatus.OK)
    public List<Product> get_expired_products(){
        return productService.getExpiredProducts();
    }

    @DeleteMapping("/deleteExpired")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete_expired_products(){
        productService.deleteExpiredProducts();
    }

    @GetMapping("/inventory")
    @ResponseStatus(HttpStatus.OK)
    public List<Product> get_stock_inventory(){
        return productService.stockInventory();
    }
}
