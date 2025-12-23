package com.tcs.boot.entity;

import lombok.Data;


@Data
public class Loan {
	
	private long loanId;
	private String borrowerName;
	private String dateBorrowed;
	private int balanceEMI;
	private boolean loanStatus;
	private double amount;
	private long tenure;

	
}

