package com.tcs.boot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;

@Entity
@Data
public class Loan {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long loanId;
	private String borrowerName;
	private String dateBorrowed2;
	@Temporal(TemporalType.DATE)
	private String dateBorrowed;
	private int balanceEMI;
	private boolean loanStatus;
	private double amount;
	private long tenure;

	
}

