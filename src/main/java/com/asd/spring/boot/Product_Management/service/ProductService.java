package com.asd.spring.boot.Product_Management.service;

import com.asd.spring.boot.Product_Management.entity.Product;
import com.asd.spring.boot.Product_Management.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Product add_product(Product product){
        Optional<Product> p = productRepository.findByName(product.getName());
        if(p.isPresent()){
            Product p1 = p.get();
            p1.setStock(product.getStock()+p.get().getStock());
            return productRepository.save(p1);
        }else {
            product.setCreateDate(new Date());
            return productRepository.save(product);
        }
    }

    public Product enable_product(Product product){
        Optional<Product> p = productRepository.findById(product.getId());
        if(p.isPresent()){
            Product pr = p.get();
            if(!pr.isDisponibilite()){
                pr.setDisponibilite(true);
                productRepository.save(pr);
            }else {
                throw new RuntimeException("This product is already enabled");
            }
            return pr;
        }else {
            throw new RuntimeException("This product does not exist");
        }
    }


    public Product disable_product(Product product){
        Optional<Product> p = productRepository.findById(product.getId());
        if(p.isPresent()){
            Product pr = p.get();
            if(pr.isDisponibilite()){
                pr.setDisponibilite(false);
                productRepository.save(pr);
            }else {
                throw new RuntimeException("This product is already disabled");
            }
            return pr;
        }
        else {
            throw new RuntimeException("This product does not exist");
        }
    }

    public Product update_product(Product product){
        Optional<Product> p = productRepository.findById(product.getId());
        if(p.isPresent()){
            Product new_product = p.get();
            if(product.getName() != null){
                new_product.setName(product.getName());
            }
            if(product.getPrice() != null){
                new_product.setPrice(product.getPrice());
            }
            if(product.getDescription() != null){
                new_product.setDescription(product.getDescription());
            }
            if (product.getCategory() != null) {
                new_product.setCategory(product.getCategory());
            }
            return productRepository.save(new_product);
        }
        throw  new RuntimeException("This product does not exist");
    }

    public void delete_product(Product product){
        Optional<Product> p = productRepository.findByName(product.getName());
        p.ifPresent(value -> productRepository.delete(value));
        throw  new RuntimeException("This product does not exist");
    }

    public List<Product> get_all_products(){
        return productRepository.findAll();
    }

    public List<Product> getProductByPrice(BigDecimal price){
       return productRepository.getProductsByPrice(price);
    }

    public  List<Product> getProductByCategory(String category){
        return productRepository.getProductsByCategory(category);
    }

    public List<Product> getExpiredProducts(){
        List<Product> products = productRepository.findAll();
        List<Product> expiredProducts = new ArrayList<>();
        for(Product p : products){
            if(p.getExpirationDate().before(new Date())){
                expiredProducts.add(p);
            }
        }
        return expiredProducts;
    }

    public void deleteExpiredProducts(){
        List<Product> products = productRepository.findAll();
        for(Product p : products){
            if(p.getExpirationDate().before(new Date())){
                productRepository.delete(p);
            }
        }
    }

    public List<Product> stockInventory(){
        List<Product> products = productRepository.findAll();
        List<Product> stock_inventory = new ArrayList<>();
        for(Product p : products){
            if(p.getStock() <= 5){
                stock_inventory.add(p);
            }
        }
        return stock_inventory;
    }


}
