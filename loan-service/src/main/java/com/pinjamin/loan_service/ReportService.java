package com.pinjamin.loan_service;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

// Logika bisnis laporan tunggakan
@Service
public class ReportService {
    private final InstallmentRepository repository;

    // Menerima repository lewat constructor injection
    public ReportService(InstallmentRepository repository) {
        this.repository = repository;
    }

    // Mengelompokkan tunggakan dengan Java Stream dan menjumlahkan tiap kelompok
    public List<OverdueGroup> overdue(int minDays) {
        return repository.findOverdueLoans(minDays).stream()
                .collect(Collectors.groupingBy(
                        loan -> category(loan.getDaysLate()),
                        LinkedHashMap::new,
                        Collectors.toList()))
                .entrySet().stream()
                .map(entry -> new OverdueGroup(
                        entry.getKey(),
                        entry.getValue().size(),
                        entry.getValue().stream()
                                .map(OverdueLoan::getOverdueAmount)
                                .reduce(BigDecimal.ZERO, BigDecimal::add),
                        entry.getValue()))
                .toList();
    }

    // Menentukan kelompok berdasarkan lama telat
    private String category(int daysLate) {
        if (daysLate <= 30) return "1-30 days";
        if (daysLate <= 60) return "31-60 days";
        return "over 60 days";
    }
}
