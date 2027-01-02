package com.pinjamin.loan_service;

import org.springframework.data.jpa.repository.JpaRepository;

// Repository untuk akses data tabel loans
public interface LoanRepository extends JpaRepository<Loan, Long> {
    // Memeriksa apakah nasabah punya pinjaman
    boolean existsByCustomerId(Long customerId);
}