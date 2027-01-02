package com.pinjamin.loan_service;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Endpoint REST untuk data pinjaman
@RestController
@RequestMapping("/loans")
public class LoanController {
    private final LoanService service;

    // Menerima service lewat constructor injection
    public LoanController(LoanService service) {
        this.service = service;
    }

    // POST /loans untuk mengajukan pinjaman
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Loan apply(@Valid @RequestBody LoanRequest request) {
        return service.apply(request);
    }

    // GET /loans untuk melihat semua pinjaman
    @GetMapping
    public List<Loan> findAll() {
        return service.findAll();
    }

    // GET /loans/{id} untuk melihat satu pinjaman
    @GetMapping("/{id}")
    public Loan findById(@PathVariable Long id) {
        return service.findById(id);
    }

    // POST /loans/{id}/approve untuk menyetujui pinjaman
    @PostMapping("/{id}/approve")
    public Loan approve(@PathVariable Long id) {
        return service.approve(id);
    }

    // POST /loans/{id}/reject untuk menolak pinjaman
    @PostMapping("/{id}/reject")
    public Loan reject(@PathVariable Long id) {
        return service.reject(id);
    }

    // GET /loans/{id}/installments untuk melihat jadwal cicilan
    @GetMapping("/{id}/installments")
    public List<Installment> findInstallments(@PathVariable Long id) {
        return service.findInstallments(id);
    }

    // GET /loans/customers/{customerId}/exists dipakai user-service sebelum menghapus nasabah
    @GetMapping("/customers/{customerId}/exists")
    public boolean hasLoans(@PathVariable Long customerId) {
        return service.hasLoans(customerId);
    }
}