package com.asd.spring.boot.Product_Management.service;

import com.asd.spring.boot.Product_Management.RoleType;
import com.asd.spring.boot.Product_Management.StatutCommande;
import com.asd.spring.boot.Product_Management.entity.Customer;
import com.asd.spring.boot.Product_Management.entity.Order;
import com.asd.spring.boot.Product_Management.entity.OrderItem;
import com.asd.spring.boot.Product_Management.entity.Product;
import com.asd.spring.boot.Product_Management.repository.CustomerRepository;
import com.asd.spring.boot.Product_Management.repository.OrderItemRepository;
import com.asd.spring.boot.Product_Management.repository.OrderRepository;
import com.asd.spring.boot.Product_Management.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class OrderService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private ProductRepository productRepository;

    public Order order(Order order, Integer idCustomer , Integer idProduct , int quantity){
        Optional<Customer> c = customerRepository.findById(idCustomer);
        if(c.isPresent()){
            Customer customer = c.get();

            if(customer.getRole().equals(RoleType.CUSTOMER)){
                order.setCustomer(customer);
                order.setCommandeDate(new Date());
                order.setCommandeStatut(StatutCommande.WAITING);
                Optional<Product> p =  productRepository.findById(idProduct);

                if(p.isPresent()){
                    OrderItem orderItem = new OrderItem();
                    orderItem.setOrder(order);
                    orderItem.setProduct(p.get());
                    orderItem.setQuantity(quantity);
                    orderItemRepository.save(orderItem);
                    return orderRepository.save(order);
                }
                throw new RuntimeException("This product is not found");
            }
            else{
                throw new RuntimeException("You should be a customer");
            }
        }
        throw new RuntimeException("This user does not exist");
    }


    public Order order_treatement(Integer orderId){
        Optional<Order> o =  orderRepository.findById(orderId);
        if(o.isPresent()){
            Order orderTreatement = o.get();
            List<Product> products = orderTreatement.getProducts();
            for (Product p : products){
                if (p.getStock() > 0 && p.isDisponibilite()){
                    p.setStock(p.getStock() - 1);
                    orderTreatement.setCommandeStatut(StatutCommande.ACCEPTED);
                    orderTreatement.setDeliveryDate(new Date());
                }
                else{
                    orderTreatement.setCommandeStatut(StatutCommande.REJECTED);
                }
            }
            return orderRepository.save(orderTreatement);
        }
        throw new RuntimeException("This order does not exist");
    }


    @Transactional
    public Order processOrder(Integer orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        List<Product> products = order.getProducts();

        // Vérifier si tous les produits sont disponibles
        boolean allAvailable = products.stream()
                .allMatch(p -> p.getStock() > 0 && p.isDisponibilite());

        int nbr_product = 0;
        if (allAvailable) {
            for (Product p : products) {
                p.setStock(p.getStock() - 1);
                productRepository.save(p); // Important : enregistrer la modification
            }

            order.setCommandeStatut(StatutCommande.ACCEPTED);
            order.setDeliveryDate(new Date());
        } else {
            order.setCommandeStatut(StatutCommande.REJECTED);
        }

        return orderRepository.save(order);
    }



    public List<Order> getOrders(){
        return orderRepository.findAll();
    }

    public List<Order> getAcceptedOrders(){
        List<Order> orders = orderRepository.findAll();
        List<Order> acceptedOrders = new ArrayList<>();
        for (Order o : orders){
            if(o.getCommandeStatut().equals(StatutCommande.ACCEPTED)){
                  acceptedOrders.add(o);
            }
        }
        return acceptedOrders;
    }

    public List<Order> getRejectedOrders(){
        List<Order> orders = orderRepository.findAll();
        List<Order> rejectedOrders = new ArrayList<>();
        for (Order o : orders){
            if(o.getCommandeStatut().equals(StatutCommande.REJECTED)){
                rejectedOrders.add(o);
            }
        }
        return rejectedOrders;
    }


    public List<Order> getPendingOrders(){
        List<Order> orders = orderRepository.findAll();
        List<Order> pendingOrders = new ArrayList<>();
        for (Order o : orders){
            if(o.getCommandeStatut().equals(StatutCommande.WAITING)){
                pendingOrders.add(o);
            }
        }
        return pendingOrders;
    }


    public List<Order> getOrdersByCustomerId(Integer idCustomer){
        Optional<Customer> c = customerRepository.findById(idCustomer);
        List<Order> orders = orderRepository.findAll();
        List<Order> ordersByCustomer = new ArrayList<>();
        if(c.isPresent()){
            Customer customer = c.get();
            for(Order o : orders){
                if(o.getCustomer().equals(customer)){
                    ordersByCustomer.add(o);
                }
            }
            return ordersByCustomer;
        }
        throw new RuntimeException("This user does not exist");
    }


}
