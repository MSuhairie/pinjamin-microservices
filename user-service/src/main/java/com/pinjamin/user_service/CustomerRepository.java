package com.pinjamin.user_service;

import org.springframework.data.jpa.repository.JpaRepository;

// Repository untuk akses data tabel customers
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // Memeriksa apakah NIK sudah terdaftar
    boolean existsByNationalId(String nationalId);

    // Memeriksa apakah NIK dipakai nasabah lain
    boolean existsByNationalIdAndIdNot(String nationalId, Long id);
}