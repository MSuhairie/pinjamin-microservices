package com.pinjamin.loan_service;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

// Unit test untuk pengelompokan laporan tunggakan
class ReportServiceTest {

    // Memastikan tunggakan dikelompokkan dan dijumlahkan dengan benar
    @Test
    void groupsOverdueLoansByDaysLate() {
        List<OverdueLoan> loans = List.of(loan(75, "300"), loan(30, "100"), loan(10, "200"), loan(31, "50"));
        InstallmentRepository repository = mock(InstallmentRepository.class);
        when(repository.findOverdueLoans(1)).thenReturn(loans);

        List<OverdueGroup> result = new ReportService(repository).overdue(1);

        assertEquals(3, result.size());
        assertEquals("over 60 days", result.get(0).category());
        assertEquals("1-30 days", result.get(1).category());
        assertEquals(2, result.get(1).totalLoans());
        assertEquals(new BigDecimal("300"), result.get(1).totalAmount());
        assertEquals("31-60 days", result.get(2).category());
    }

    // Membuat data tunggakan palsu
    private OverdueLoan loan(int daysLate, String amount) {
        OverdueLoan loan = mock(OverdueLoan.class);
        when(loan.getDaysLate()).thenReturn(daysLate);
        when(loan.getOverdueAmount()).thenReturn(new BigDecimal(amount));
        return loan;
    }
}
