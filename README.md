# Pinjamin

Proyek kecil pinjaman online. Nasabah didaftarkan, mengajukan pinjaman, lalu setelah disetujui dibuatkan jadwal cicilan. Ada juga laporan untuk melihat siapa yang telat bayar.

Isinya dua service dengan database terpisah:

- `user-service` (port 8081) untuk data nasabah
- `loan-service` (port 8080) untuk pinjaman, cicilan, dan laporan

Sebelum menyimpan pengajuan, `loan-service` bertanya dulu ke `user-service` apakah nasabahnya ada.

Dibuat dengan Java 25, Spring Boot 4, PostgreSQL 16, dan Docker Compose.

## Menjalankan

Buat file `.env` di folder utama:

```
DB_PASSWORD=bebas
```

Lalu:

```
docker compose up --build
```

## Endpoint

user-service:

- `POST /customers`, `GET /customers`, `GET /customers/{id}`

loan-service:

- `POST /loans`, `GET /loans`, `GET /loans/{id}`
- `POST /loans/{id}/approve` atau `/reject`
- `GET /loans/{id}/installments`
- `POST /installments/{id}/pay`
- `GET /reports/overdue?minDays=1`

Contoh body:

```json
{ "fullName": "Budi", "nationalId": "3171000000000001", "monthlyIncome": 8000000 }
{ "customerId": 1, "amount": 5000000, "tenorMonths": 6 }
```

Pinjaman minimal Rp500.000, tenor 1-24 bulan, bunga flat 1% per bulan.

## Laporan tunggakan

Query-nya native SQL di `InstallmentRepository`, lalu hasilnya dikelompokkan dengan Java Stream di `ReportService` (1-30, 31-60, dan di atas 60 hari).

Cicilan baru tentu belum telat. Untuk mencoba, mundurkan jatuh temponya:

```
docker compose exec postgres psql -U pinjol -d pinjamin_loan_db -c "UPDATE installments SET due_date = due_date - INTERVAL '3 months' WHERE loan_id = 1;"
```

## Yang belum ada

Belum ada login dan unit test untuk logika bisnis. Pembayaran juga masih simulasi.
