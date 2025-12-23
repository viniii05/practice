package com.tcs.boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tcs.boot.entity.Loan;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
	List<Loan> findByBorrowerName(String borrowerName);

	List<Loan> findByBorrowerNameOrderByBorrowerName(String borrowerName);

	List<Loan> findByLoanStatus(boolean loanStatus);

	List<Loan> findByTenureLessThan(int tenure);

	List<Loan> findByTenureBetween(int tenure1, int tenure2);

//    List<Loan> findByDateBorrowedBefore(LocalDate dateBorrowed);
	List<Loan> findByBalanceEMIGreaterThanEqual(int balanceEMI);

	@Query(value = "SELECT * FROM Loan l where l.tenure = :tenure AND l.BalanceEMI = :balEMI", nativeQuery = true)
	public Optional<Loan> findByTenureAndBalanceEMI(@Param("tenure") int tenure, @Param("balEMI") int balEMI);

	@Query("Select l.borrowerName, l.balanceEMI from Loan l where l.loanId = :id")
	String findBorrowerNameAndBalanceEMIById(@Param("id") Long id);

	@Query("Select l.borrowerName from Loan l where l.loanId= :id")
	String findBorrowerNameById(@Param("id") Long id);
}
