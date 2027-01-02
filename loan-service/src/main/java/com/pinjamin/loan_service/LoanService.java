package com.pinjamin.loan_service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.IntStream;

// Logika bisnis pengajuan, persetujuan, dan pencarian pinjaman
@Service
public class LoanService {
    private final LoanRepository repository;
    private final CustomerClient customerClient;
    private final InstallmentRepository installmentRepository;

    // Menerima dependency lewat constructor injection
    public LoanService(LoanRepository repository, CustomerClient customerClient,
                       InstallmentRepository installmentRepository) {
        this.repository = repository;
        this.customerClient = customerClient;
        this.installmentRepository = installmentRepository;
    }

    // Mengajukan pinjaman setelah nasabah dipastikan ada
    public Loan apply(LoanRequest request) {
        customerClient.verifyExists(request.customerId());
        return repository.save(new Loan(request.customerId(), request.amount(), request.tenorMonths()));
    }

    // Mengambil semua pinjaman
    public List<Loan> findAll() {
        return repository.findAll();
    }

    // Mencari pinjaman berdasarkan id
    public Loan findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found"));
    }

    // Menyetujui pinjaman dan membuat jadwal cicilannya dalam satu transaksi
    @Transactional
    public Loan approve(Long id) {
        Loan loan = findPending(id);
        loan.approve();
        installmentRepository.saveAll(createSchedule(loan));
        return loan;
    }

    // Menolak pinjaman yang masih menunggu
    @Transactional
    public Loan reject(Long id) {
        Loan loan = findPending(id);
        loan.reject();
        return loan;
    }

    // Mengambil jadwal cicilan satu pinjaman
    public List<Installment> findInstallments(Long loanId) {
        findById(loanId);
        return installmentRepository.findByLoanIdOrderByInstallmentNumber(loanId);
    }

    // Membayar satu cicilan, lalu melunasi pinjaman jika semua sudah dibayar
    @Transactional
    public Installment pay(Long installmentId) {
        Installment installment = installmentRepository.findById(installmentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Installment not found"));
        if (installment.getPaidDate() != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Installment already paid");
        }
        installment.markPaid();
        if (!installmentRepository.existsByLoanIdAndPaidDateIsNull(installment.getLoanId())) {
            findById(installment.getLoanId()).payOff();
        }
        return installment;
    }

    // Mencari pinjaman yang statusnya masih PENDING
    private Loan findPending(Long id) {
        Loan loan = findById(id);
        if (loan.getStatus() != LoanStatus.PENDING) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Loan already processed");
        }
        return loan;
    }

    // Menghitung cicilan bunga flat, sisa pembulatan masuk ke cicilan terakhir
    private List<Installment> createSchedule(Loan loan) {
        int tenor = loan.getTenorMonths();
        BigDecimal interest = loan.getAmount()
                .multiply(loan.getInterestRate())
                .multiply(BigDecimal.valueOf(tenor))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        BigDecimal total = loan.getAmount().add(interest);
        BigDecimal monthly = total.divide(BigDecimal.valueOf(tenor), 2, RoundingMode.DOWN);
        BigDecimal last = total.subtract(monthly.multiply(BigDecimal.valueOf(tenor - 1)));
        LocalDate today = LocalDate.now();

        return IntStream.rangeClosed(1, tenor)
                .mapToObj(n -> new Installment(loan.getId(), n, n == tenor ? last : monthly, today.plusMonths(n)))
                .toList();
    }

    // Memeriksa apakah nasabah punya pinjaman
    public boolean hasLoans(Long customerId) {
        return repository.existsByCustomerId(customerId);
    }
}