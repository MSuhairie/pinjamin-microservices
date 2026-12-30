# Pinjamin Microservices

Mini project pinjaman online: daftar nasabah, pengajuan dan persetujuan pinjaman, jadwal dan pembayaran cicilan, serta laporan tunggakan.

## Teknologi

Java 25, Spring Boot 4, Spring Data JPA, PostgreSQL 16, Docker Compose

## Arsitektur

| Service | Port | Database | Tugas |
|---|---|---|---|
| `user-service` | 8081 | `pinjamin_user_db` | Data nasabah |
| `loan-service` | 8080 | `pinjamin_loan_db` | Pinjaman, cicilan, laporan |

`loan-service` memeriksa nasabah ke `user-service` lewat REST. Tiap service punya database sendiri.

## Cara Menjalankan

Kebutuhan: Docker Desktop, serta port 8080 dan 8081 yang kosong.

1. Clone repo, lalu masuk ke folder proyek.
2. Buat file `.env` di folder utama:

   ```
   DB_PASSWORD=isi_password_bebas
   ```

3. Jalankan:

   ```
   docker compose up --build
   ```

Database dibuat otomatis oleh `init.sql`, dan tabel dibuat oleh aplikasi saat start.

## Endpoint

### user-service (`http://localhost:8081`)

| Method | URL | Fungsi |
|---|---|---|
| POST | `/customers` | Daftar nasabah |
| GET | `/customers` | Lihat semua nasabah |
| GET | `/customers/{id}` | Lihat detail nasabah |

```json
{ "fullName": "Budi", "nationalId": "3171000000000001", "monthlyIncome": 8000000 }
```

### loan-service (`http://localhost:8080`)

| Method | URL | Fungsi |
|---|---|---|
| POST | `/loans` | Ajukan pinjaman |
| GET | `/loans` | Lihat semua pinjaman |
| GET | `/loans/{id}` | Lihat detail pinjaman |
| POST | `/loans/{id}/approve` | Setujui dan buat jadwal cicilan |
| POST | `/loans/{id}/reject` | Tolak pinjaman |
| GET | `/loans/{id}/installments` | Lihat jadwal cicilan |
| POST | `/installments/{id}/pay` | Bayar cicilan |
| GET | `/reports/overdue?minDays=1` | Laporan tunggakan |

```json
{ "customerId": 1, "amount": 5000000, "tenorMonths": 6 }
```

## Aturan Bisnis

- Pinjaman minimal Rp500.000, tenor 1 sampai 24 bulan.
- Bunga flat 1% per bulan.
- Status: `PENDING`, `APPROVED`, `REJECTED`, `PAID_OFF`.
- Pinjaman menjadi `PAID_OFF` setelah semua cicilan dibayar.

## Mencoba Laporan Tunggakan

Cicilan baru belum jatuh tempo. Untuk simulasi, setujui satu pinjaman, lalu mundurkan jatuh temponya (sesuaikan `loan_id`):

```
docker compose exec postgres psql -U pinjol -d pinjamin_loan_db -c "UPDATE installments SET due_date = due_date - INTERVAL '3 months' WHERE loan_id = 1;"
```

## Letak Kemampuan yang Ditunjukkan

| Kemampuan | Lokasi |
|---|---|
| Spring IoC | Controller, service, dan `CustomerClient` dengan constructor injection |
| Java Stream | `ReportService` (`groupingBy`, `map`, `reduce`), `LoanService` (`IntStream`) |
| Native SQL | `InstallmentRepository.findOverdueLoans` (`JOIN`, `GROUP BY`, `HAVING`, agregasi) |
| Microservices dan Containerization | `user-service`, `loan-service`, `Dockerfile`, `compose.yaml` |

## Batasan

- Belum ada login, sehingga semua endpoint bisa diakses siapa saja.
- Pembayaran hanya simulasi.
- Belum ada unit test untuk logika bisnis.
