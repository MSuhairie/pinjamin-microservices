package com.pinjamin.loan_service;

import java.math.BigDecimal;
import java.util.List;

// Ringkasan satu kelompok lama keterlambatan
public record OverdueGroup(
        String category,
        int totalLoans,
        BigDecimal totalAmount,
        List<OverdueLoan> loans
) {}
