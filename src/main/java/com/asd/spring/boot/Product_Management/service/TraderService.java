package com.asd.spring.boot.Product_Management.service;

import com.asd.spring.boot.Product_Management.RoleType;
import com.asd.spring.boot.Product_Management.entity.Product;
import com.asd.spring.boot.Product_Management.entity.Trader;
import com.asd.spring.boot.Product_Management.entity.User;
import com.asd.spring.boot.Product_Management.repository.TraderRepository;
import com.asd.spring.boot.Product_Management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TraderService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private TraderRepository traderRepository;

    public Trader trader_register(Trader trader){
        Optional<User> t = userRepository.findByEmail(trader.getEmail());
        if(t.isPresent()){
            throw new RuntimeException("This email already exists");
        }
        trader.setPassword(bCryptPasswordEncoder.encode(trader.getPassword()));
        trader.setRole(RoleType.TRADER);
        return traderRepository.save(trader);
    }


}
