package com.tcs.boot.controller;

import java.util.*;
import java.util.Map;

import org.springframework.http.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.boot.DTO.LoanRequest;
import com.tcs.boot.entity.Loan;
import com.tcs.boot.service.LoanService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/loan/api/v1.0")
public class LoanController {
	@Autowired
	LoanService service;
//		 http://localhost:9999/loan/api/v1.0/create

	@PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Loan> loanApplication(@RequestBody Loan loan) {
//		return service.addLoan(loan);
		// return new ResponseEntity<loan>(HttpStatus.CREATED);
		Loan newloanLoan = service.addLoan(loan);

		HttpHeaders headers = new HttpHeaders();
		headers.add("xx-created-by", "me");
		headers.add("content-type", "application/json");
		return new ResponseEntity<Loan>(newloanLoan, headers, HttpStatus.OK);
//		return new ResponseEntity<Loan> (newloanLoan,HttpStatus.OK);
//		return ResponseEntity.status(HttpStatus.CREATED).body(service.addLoan(loan));
	}

	@GetMapping("/fetch/{id}")

	public ResponseEntity<Loan> getLoanById(@PathVariable long id) {

		Loan loan = service.getLoan(id);

		if (loan != null) {

			return ResponseEntity.ok(loan);

		} else {

			throw new IllegalArgumentException("Invalid loan Id " + id);//
		}

	}

	@GetMapping("all")
	public List<Loan> getLoans() {
		return service.getLoans();
	}

	@PutMapping("/modify") // complete update
	public Loan doUpdate(@RequestBody Loan loan) {
		return service.update(loan);
	}

	@PutMapping("/modify2") // complete update

	public Loan doUpdate2(@RequestBody Loan loan) {
		return service.update2(loan);
	}

	@DeleteMapping("/remove/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		service.remove(id);

		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

}
