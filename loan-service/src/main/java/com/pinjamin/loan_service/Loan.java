package com.pinjamin.loan_service;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

// Entity yang memetakan data pinjaman ke tabel loans
@Entity
@Table(name = "loans")
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long customerId;
    private BigDecimal amount;
    private Integer tenorMonths;
    private BigDecimal interestRate;
    @Enumerated(EnumType.STRING)
    private LoanStatus status;
    private LocalDateTime appliedAt;

    // Constructor kosong yang dibutuhkan JPA
    protected Loan() {}

    // Constructor untuk membuat pengajuan pinjaman baru
    public Loan(Long customerId, BigDecimal amount, Integer tenorMonths) {
        this.customerId = customerId;
        this.amount = amount;
        this.tenorMonths = tenorMonths;
        this.interestRate = new BigDecimal("1.0");
        this.status = LoanStatus.PENDING;
        this.appliedAt = LocalDateTime.now();
    }

    // Menyetujui pinjaman
    public void approve() { this.status = LoanStatus.APPROVED; }
    // Menolak pinjaman
    public void reject() { this.status = LoanStatus.REJECTED; }

    // Menandai pinjaman lunas
    public void payOff() { this.status = LoanStatus.PAID_OFF; }

    // Mengambil id pinjaman
    public Long getId() { return id; }
    // Mengambil id nasabah
    public Long getCustomerId() { return customerId; }
    // Mengambil jumlah pinjaman
    public BigDecimal getAmount() { return amount; }
    // Mengambil tenor dalam bulan
    public Integer getTenorMonths() { return tenorMonths; }
    // Mengambil bunga flat per bulan (persen)
    public BigDecimal getInterestRate() { return interestRate; }
    // Mengambil status pinjaman
    public LoanStatus getStatus() { return status; }
    // Mengambil waktu pengajuan
    public LocalDateTime getAppliedAt() { return appliedAt; }
}
