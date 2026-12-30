package com.pinjamin.loan_service;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

// Entity yang memetakan jadwal cicilan ke tabel installments
@Entity
@Table(name = "installments")
public class Installment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "loan_id")
    private Long loanId;
    private Integer installmentNumber;
    private BigDecimal amount;
    private LocalDate dueDate;
    private LocalDate paidDate;

    // Constructor kosong yang dibutuhkan JPA
    protected Installment() {}

    // Constructor untuk membuat satu baris jadwal cicilan
    public Installment(Long loanId, Integer installmentNumber, BigDecimal amount, LocalDate dueDate) {
        this.loanId = loanId;
        this.installmentNumber = installmentNumber;
        this.amount = amount;
        this.dueDate = dueDate;
    }

    // Menandai cicilan sudah dibayar hari ini
    public void markPaid() { this.paidDate = LocalDate.now(); }

    // Mengambil id cicilan
    public Long getId() { return id; }
    // Mengambil id pinjaman
    public Long getLoanId() { return loanId; }
    // Mengambil urutan cicilan
    public Integer getInstallmentNumber() { return installmentNumber; }
    // Mengambil nominal cicilan
    public BigDecimal getAmount() { return amount; }
    // Mengambil tanggal jatuh tempo
    public LocalDate getDueDate() { return dueDate; }
    // Mengambil tanggal bayar, kosong jika belum dibayar
    public LocalDate getPaidDate() { return paidDate; }
}
