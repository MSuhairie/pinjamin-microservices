package com.pinjamin.user_service;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Endpoint REST untuk data nasabah
@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService service;

    // Menerima service lewat constructor injection
    public CustomerController(CustomerService service) {
        this.service = service;
    }

    // POST /customers untuk mendaftarkan nasabah
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Customer register(@Valid @RequestBody CustomerRequest request) {
        return service.register(request);
    }

    // GET /customers untuk melihat semua nasabah
    @GetMapping
    public List<Customer> findAll() {
        return service.findAll();
    }

    // GET /customers/{id} untuk melihat satu nasabah
    @GetMapping("/{id}")
    public Customer findById(@PathVariable Long id) {
        return service.findById(id);
    }

    // PUT /customers/{id} untuk mengubah data nasabah
    @PutMapping("/{id}")
    public Customer update(@PathVariable Long id, @Valid @RequestBody CustomerRequest request) {
        return service.update(id, request);
    }

    // DELETE /customers/{id} untuk menghapus nasabah
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}