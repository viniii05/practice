package com.tcs.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime transactionDate;

    @ManyToOne
    private Account account;

    private BigDecimal amount;
    private String type; // e.g., DEPOSIT, WITHDRAWAL

    // Any other fields as necessary
}
