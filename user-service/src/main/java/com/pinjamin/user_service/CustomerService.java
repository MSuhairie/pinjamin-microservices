package com.pinjamin.user_service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

// Logika bisnis pendaftaran dan pencarian nasabah
@Service
public class CustomerService {
    private final CustomerRepository repository;

    private final LoanClient loanClient;

    // Menerima dependency lewat constructor injection
    public CustomerService(CustomerRepository repository, LoanClient loanClient) {
        this.repository = repository;
        this.loanClient = loanClient;
    }

    // Mendaftarkan nasabah baru dan menolak NIK yang sudah ada
    public Customer register(CustomerRequest request) {
        if (repository.existsByNationalId(request.nationalId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "National ID already registered");
        }
        return repository.save(new Customer(request.fullName(), request.nationalId(), request.monthlyIncome()));
    }

    // Mengambil semua data nasabah
    public List<Customer> findAll() {
        return repository.findAll();
    }

    // Mencari nasabah berdasarkan id
    public Customer findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
    }

    // Mengubah data nasabah yang sudah ada
    @Transactional
    public Customer update(Long id, CustomerRequest request) {
        Customer customer = findById(id);
        if (repository.existsByNationalIdAndIdNot(request.nationalId(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "National ID already registered");
        }
        customer.update(request.fullName(), request.nationalId(), request.monthlyIncome());
        return customer;
    }

    // Menghapus data nasabah
    public void delete(Long id) {
        Customer customer = findById(id);
        if (loanClient.hasLoans(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Customer has loans");
        }
        repository.delete(customer);
    }
}