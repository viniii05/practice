package com.tcs.service;


import com.tcs.entity.*;
import com.tcs.repositroy.AccountRepository;
import com.tcs.repositroy.TransactionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class BankingService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Transactional
    public Account createAccount(String accountNumber, String accountHolderName, BigDecimal initialBalance) {
        Account account = new Account();
        account.setAccountNumber(accountNumber);
        account.setAccountHolderName(accountHolderName);
        account.setBalance(initialBalance);
        return accountRepository.save(account);
    }

    @Transactional
    public Transaction deposit(String accountNumber, BigDecimal amount) {
        Account account = accountRepository.findByAccountNumber(accountNumber);
        if (account == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Invalid account or deposit amount");
        }
        account.setBalance(account.getBalance().add(amount));
        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setAmount(amount);
        transaction.setType("DEPOSIT");
        transaction.setTransactionDate(java.time.LocalDateTime.now());
        transactionRepository.save(transaction);
        return transaction;
    }

    @Transactional
    public Transaction withdraw(String accountNumber, BigDecimal amount) {
        Account account = accountRepository.findByAccountNumber(accountNumber);
        if (account == null || amount.compareTo(BigDecimal.ZERO) <= 0 || account.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Invalid account or insufficient funds");
        }
        account.setBalance(account.getBalance().subtract(amount));
        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setAmount(amount);
        transaction.setType("WITHDRAWAL");
        transaction.setTransactionDate(java.time.LocalDateTime.now());
        transactionRepository.save(transaction);
        return transaction;
    }
    
    public Account getAccountByUser(User user) {
        if (user != null) {
            Account account = accountRepository.findByUser(user);
            if (account != null) {
                return account;
            } else {
                throw new IllegalArgumentException("Account not found for user: " + user.getUsername());
            }
        }
        return null;
    }
}

