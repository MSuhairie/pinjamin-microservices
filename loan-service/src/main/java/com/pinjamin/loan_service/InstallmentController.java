package com.pinjamin.loan_service;

import org.springframework.web.bind.annotation.*;

// Endpoint REST untuk pembayaran cicilan
@RestController
@RequestMapping("/installments")
public class InstallmentController {
    private final LoanService service;

    // Menerima service lewat constructor injection
    public InstallmentController(LoanService service) {
        this.service = service;
    }

    // POST /installments/{id}/pay untuk membayar satu cicilan
    @PostMapping("/{id}/pay")
    public Installment pay(@PathVariable Long id) {
        return service.pay(id);
    }
}
