package com.tcs.service;


import com.tcs.DTO.RegistrationDto;
import com.tcs.entity.*;
import com.tcs.repositroy.UserRepository;
import com.tcs.repositroy.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class RegistrationService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User registerUser(RegistrationDto registrationDto) {
        // Check if the username already exists
        if (userRepository.findByUsername(registrationDto.getUsername()) != null) {
            throw new IllegalArgumentException("Username already exists");
        }

        // Create and save the new user
        User user = new User();
        user.setUsername(registrationDto.getUsername());
        user.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
        user.setFullName(registrationDto.getFullName());
        user.setEmail(registrationDto.getEmail());
        user.setNumber(registrationDto.getNumber());
        user = userRepository.save(user);

        // Create an associated account
        Account account = new Account();
        account.setAccountHolderName(user.getFullName());
        account.setAccountNumber(generateAccountNumber());
        account.setBalance(BigDecimal.ZERO);
        account.setUser(user); // Link account to user
       
        accountRepository.save(account);

        return user;
    }

    private String generateAccountNumber() {
        // Generate a unique account number (this is just an example)
        return "ACC" + System.currentTimeMillis();
    }
}

