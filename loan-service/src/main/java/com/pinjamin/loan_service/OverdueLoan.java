package com.pinjamin.loan_service;

import java.math.BigDecimal;

// Wadah satu baris hasil query tunggakan
public interface OverdueLoan {
    // Mengambil id pinjaman
    Long getLoanId();
    // Mengambil id nasabah
    Long getCustomerId();
    // Mengambil jumlah cicilan yang menunggak
    Long getOverdueCount();
    // Mengambil total nominal tunggakan
    BigDecimal getOverdueAmount();
    // Mengambil lama telat dalam hari
    Integer getDaysLate();
}
