package com.pinjamin.loan_service;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

// Bentuk data dan validasi input pengajuan pinjaman
public record LoanRequest(
        @NotNull Long customerId,
        @NotNull @DecimalMin("500000") BigDecimal amount,
        @NotNull @Min(1) @Max(24) Integer tenorMonths
) {}
