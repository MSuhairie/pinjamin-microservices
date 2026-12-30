package com.pinjamin.loan_service;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// Unit test untuk jadwal cicilan dan pembayaran
class LoanServiceTest {
    private final LoanRepository loanRepository = mock(LoanRepository.class);
    private final InstallmentRepository installmentRepository = mock(InstallmentRepository.class);
    private final LoanService service =
            new LoanService(loanRepository, mock(CustomerClient.class), installmentRepository);

    // Memastikan total cicilan sama dengan pokok ditambah bunga flat
    @Test
    @SuppressWarnings("unchecked")
    void approveCreatesFlatInterestSchedule() {
        Loan loan = new Loan(1L, new BigDecimal("5000000"), 6);
        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));

        service.approve(1L);

        ArgumentCaptor<List<Installment>> captor = ArgumentCaptor.forClass(List.class);
        verify(installmentRepository).saveAll(captor.capture());
        List<Installment> schedule = captor.getValue();
        BigDecimal total = schedule.stream()
                .map(Installment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        assertEquals(LoanStatus.APPROVED, loan.getStatus());
        assertEquals(6, schedule.size());
        assertEquals(new BigDecimal("883333.33"), schedule.get(0).getAmount());
        assertEquals(new BigDecimal("883333.35"), schedule.get(5).getAmount());
        assertEquals(0, total.compareTo(new BigDecimal("5300000")));
    }

    // Memastikan cicilan yang sudah dibayar tidak bisa dibayar lagi
    @Test
    void payRejectsPaidInstallment() {
        Installment installment = new Installment(1L, 1, BigDecimal.TEN, LocalDate.now());
        installment.markPaid();
        when(installmentRepository.findById(1L)).thenReturn(Optional.of(installment));

        ResponseStatusException error =
                assertThrows(ResponseStatusException.class, () -> service.pay(1L));

        assertEquals(HttpStatus.CONFLICT, error.getStatusCode());
    }
}
