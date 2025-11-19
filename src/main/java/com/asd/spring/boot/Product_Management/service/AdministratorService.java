package com.asd.spring.boot.Product_Management.service;

import com.asd.spring.boot.Product_Management.entity.Administrator;
import com.asd.spring.boot.Product_Management.RoleType;
import com.asd.spring.boot.Product_Management.entity.User;
import com.asd.spring.boot.Product_Management.repository.AdministratorRepository;
import com.asd.spring.boot.Product_Management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdministratorService {

    @Autowired
    private AdministratorRepository administratorRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public Administrator saveAdministrator(Administrator administrator){
        Optional<User> admin = userRepository.findByEmail(administrator.getEmail());
        if(admin.isPresent()){
            throw  new RuntimeException("This email already exists");
        }
        administrator.setRole(RoleType.ADMINISTRATEUR);
        administrator.setPassword(passwordEncoder.encode(administrator.getPassword()));
        return administratorRepository.save(administrator);
    }
}
