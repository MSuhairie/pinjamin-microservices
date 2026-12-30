package com.pinjamin.user_service;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

// Bentuk data dan validasi input pendaftaran nasabah
public record CustomerRequest(
        @NotBlank String fullName,
        @NotNull @Pattern(regexp = "\\d{16}") String nationalId,
        @NotNull @Positive BigDecimal monthlyIncome
) {}
