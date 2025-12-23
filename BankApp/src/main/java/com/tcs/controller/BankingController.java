package com.tcs.controller;

import com.tcs.entity.*;
import com.tcs.service.BankingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/banking")
public class BankingController {

    @Autowired
    private BankingService bankingService;

    @PostMapping("/create-account")
    public ResponseEntity<Account> createAccount(@RequestParam String accountNumber,
                                                 @RequestParam String accountHolderName,
                                                 @RequestParam BigDecimal initialBalance) {
        Account account = bankingService.createAccount(accountNumber, accountHolderName, initialBalance);
        return new ResponseEntity<>(account, HttpStatus.CREATED);
    }

    @PostMapping("/deposit")
    public ResponseEntity<Transaction> deposit(@RequestParam String accountNumber,
                                               @RequestParam BigDecimal amount) {
        Transaction transaction = bankingService.deposit(accountNumber, amount);
        return new ResponseEntity<>(transaction, HttpStatus.OK);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<Transaction> withdraw(@RequestParam String accountNumber,
                                                @RequestParam BigDecimal amount) {
        Transaction transaction = bankingService.withdraw(accountNumber, amount);
        return new ResponseEntity<>(transaction, HttpStatus.OK);
    }
}
