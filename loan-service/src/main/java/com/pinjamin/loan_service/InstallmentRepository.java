package com.pinjamin.loan_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

// Repository untuk akses data tabel installments
public interface InstallmentRepository extends JpaRepository<Installment, Long> {
    // Mengambil cicilan satu pinjaman, urut dari yang pertama
    List<Installment> findByLoanIdOrderByInstallmentNumber(Long loanId);
    // Memeriksa apakah masih ada cicilan yang belum dibayar
    boolean existsByLoanIdAndPaidDateIsNull(Long loanId);

    // Native SQL: merangkum cicilan yang lewat jatuh tempo per pinjaman
    @Query(value = """
            SELECT l.id                           AS "loanId",
                   l.customer_id                  AS "customerId",
                   COUNT(i.id)                    AS "overdueCount",
                   SUM(i.amount)                  AS "overdueAmount",
                   CURRENT_DATE - MIN(i.due_date) AS "daysLate"
            FROM loans l
            JOIN installments i ON i.loan_id = l.id
            WHERE l.status = 'APPROVED'
              AND i.paid_date IS NULL
              AND i.due_date < CURRENT_DATE
            GROUP BY l.id, l.customer_id
            HAVING CURRENT_DATE - MIN(i.due_date) >= :minDays
            ORDER BY "daysLate" DESC
            """, nativeQuery = true)
    List<OverdueLoan> findOverdueLoans(@Param("minDays") int minDays);
}
