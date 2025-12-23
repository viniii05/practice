package com.tcs.boot.DTO;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class LoanRequest {
	
	@NotNull(message="Username cannot be null")
	@NotBlank(message="username cannot be blank")
	private String borrowerName;
	
	@DateTimeFormat
	private String dateBorrowed;
	
	@Size(min = 1, max = 100000)
	private int balanceEMI;
	
	
	private boolean loanStatus;
	
	@Min(message="value cannot be less than 1", value = 1)
	private double amount;
	
	@Min(message="Tenure should be greater than or equal to 3", value=3)
	private long tenure;
	
}
