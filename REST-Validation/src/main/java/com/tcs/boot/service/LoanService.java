package com.tcs.boot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tcs.boot.DTO.LoanRequest;
import com.tcs.boot.FirstTestApplication;
import com.tcs.boot.entity.Loan;
import com.tcs.boot.repository.LoanRepository;

@Service
public class LoanService  {

    @Autowired
	LoanRepository repository;


    LoanService(FirstTestApplication firstTestApplication) {
    }
	

	public Loan addLoan(LoanRequest loanDTO) {
		// TODO Auto-generated method stub
		Loan loanEntity = new Loan();
		
		loanEntity.setBorrowerName(loanDTO.getBorrowerName());
		loanEntity.setDateBorrowed(loanDTO.getDateBorrowed());
		loanEntity.setAmount(loanDTO.getAmount());
		loanEntity.setBalanceEMI(loanDTO.getBalanceEMI());
		loanEntity.setTenure(loanDTO.getTenure());
		
		return repository.save(loanEntity);
		
				
	}
	public Loan getLoan(long loanId) {
		Optional<Loan> loanOptional = repository.findById(loanId);
		return loanOptional.get();
	}
	public List<Loan> getLoans(){
		return repository.findAll();
	}
	
	public Loan update(Loan loan) {
		return repository.save(loan);
	}
	
	public Loan update2(Loan loan) {
		
		Optional<Loan> optional = repository.findById(loan.getLoanId());
		Loan tempLoan = optional.get();
        
        if(loan.getBorrowerName() !=null)
       	 tempLoan.setBorrowerName(loan.getBorrowerName());
        if(loan.getDateBorrowed() !=null)
       	 tempLoan.setDateBorrowed(loan.getDateBorrowed());
        //if( ((Integer)(loan.getTenure())) != null )
       	if(tempLoan.getTenure() != loan.getTenure() )
       		tempLoan.setTenure(loan.getTenure());
         if(tempLoan.getAmount() < loan.getAmount())		        	
       	 tempLoan.setAmount(loan.getAmount());
         if(tempLoan.isLoanStatus() != loan.isLoanStatus())
       	   tempLoan.setLoanStatus(loan.isLoanStatus());
    
				return repository.save(tempLoan);

		
		

	}
	
	public void remove(Long id) {
		Optional<Loan> loan = repository.findById(id);
		
		if(loan.isPresent()) {
			repository.deleteById(id);
		}
		else throw new IllegalArgumentException(id + " not found");
	}
}
 