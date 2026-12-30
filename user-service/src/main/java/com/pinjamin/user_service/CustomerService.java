package com.pinjamin.user_service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

// Logika bisnis pendaftaran dan pencarian nasabah
@Service
public class CustomerService {
    private final CustomerRepository repository;

    // Menerima repository lewat constructor injection
    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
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
}
