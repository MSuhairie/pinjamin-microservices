package com.pinjamin.user_service;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

// Entity yang memetakan data nasabah ke tabel customers
@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    @Column(unique = true, length = 16)
    private String nationalId;
    private BigDecimal monthlyIncome;
    private LocalDateTime createdAt;

    // Constructor kosong yang dibutuhkan JPA
    protected Customer() {}

    // Constructor untuk membuat data nasabah baru
    public Customer(String fullName, String nationalId, BigDecimal monthlyIncome) {
        this.fullName = fullName;
        this.nationalId = nationalId;
        this.monthlyIncome = monthlyIncome;
        this.createdAt = LocalDateTime.now();
    }

    // Mengubah data nasabah
    public void update(String fullName, String nationalId, BigDecimal monthlyIncome) {
        this.fullName = fullName;
        this.nationalId = nationalId;
        this.monthlyIncome = monthlyIncome;
    }

    // Mengambil id nasabah
    public Long getId() { return id; }
    // Mengambil nama nasabah
    public String getFullName() { return fullName; }
    // Mengambil NIK nasabah
    public String getNationalId() { return nationalId; }
    // Mengambil penghasilan nasabah
    public BigDecimal getMonthlyIncome() { return monthlyIncome; }
    // Mengambil waktu pendaftaran
    public LocalDateTime getCreatedAt() { return createdAt; }
}