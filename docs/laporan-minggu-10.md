# Laporan Minggu 10: Design Pattern dan Testing

## 1. Tujuan dan Ruang Lingkup

Tujuan pengerjaan minggu ke-10 adalah menerapkan design pattern Factory dan Strategy pada aplikasi Aset-Pinjam serta menambahkan pengujian untuk memastikan implementasinya berjalan dengan baik.

Ruang lingkup pengerjaan meliputi:
- Implementasi AsetFactory untuk membuat objek Ruang, Laptop, dan AlatLab.
- Implementasi LayananDenda dengan pola Strategy.
- Penambahan pengujian untuk validasi pembuatan aset dan perhitungan denda.
- Pengujian kembali fitur dari minggu 1 sampai minggu 10.

## 2. Desain

### a. Factory Pattern

Factory Pattern diterapkan pada kelas AsetFactory. Kelas ini menyediakan metode statis buat() untuk membuat objek berdasarkan jenis aset yang dipilih.

Jenis aset yang dapat dibuat adalah:
- RUANG, dengan atribut kapasitas.
- LAPTOP, dengan atribut spesifikasi dan nomor inventaris.
- ALAT_LAB, dengan atribut laboratorium dan tingkat risiko.

Pola ini digunakan agar proses pembuatan objek berada di satu tempat sehingga lebih terstruktur.

### b. Strategy Pattern

Strategy Pattern diterapkan melalui kelas LayananDenda. Kelas ini menerima objek AturanDenda melalui konstruktor, kemudian menggunakan aturan tersebut untuk menghitung denda.

Strategi yang digunakan antara lain DendaFlat dan DendaProgresif. Dengan pendekatan ini, aturan denda dapat diganti tanpa perlu mengubah implementasi LayananDenda.

## 3. Hasil Pengujian

Pengujian dilakukan menggunakan perintah:

.\scripts\uji.ps1 10

Hasil pengujian:
- Total pengujian: 71.
- Pengujian berhasil: 71.
- Failure: 0.
- Error: 0.
- Skipped: 0.
- Status build: BUILD SUCCESS.

Pengujian tambahan pada Minggu10MahasiswaTest berjumlah 11 tes. Pengujian mencakup pembuatan berbagai jenis aset, validasi input, penggunaan strategi denda, serta perhitungan denda flat dan progresif.

Bukti pengujian berupa keluaran terminal yang menunjukkan seluruh pengujian berhasil.

Commit: akan diisi setelah perubahan Minggu 10 di-commit dan di-push ke GitHub.

## 4. Keputusan dan Asumsi

Pembuatan objek aset dipusatkan melalui AsetFactory agar prosesnya lebih terstruktur.

Untuk perhitungan denda, digunakan AturanDenda sebagai strategi yang disuntikkan melalui konstruktor LayananDenda. Konstruktor menolak nilai null agar layanan selalu memiliki strategi perhitungan.

Aturan bentrok peminjaman tetap mengikuti docs/asumsi.md, yaitu peminjaman yang selesai tepat ketika peminjaman berikutnya dimulai tidak dianggap bentrok.

## 5. Kendala dan Solusi

Kendala yang ditemui adalah jumlah pengujian buatan sendiri pada package mahasiswa belum memenuhi jumlah minimal yang ditentukan.

Solusinya adalah menambahkan 11 metode pengujian pada Minggu10MahasiswaTest. Setelah penambahan tersebut, seluruh pengujian berhasil dijalankan.

## 6. Refleksi

Dari pengerjaan minggu ini, saya lebih memahami bahwa Factory Pattern membantu memusatkan proses pembuatan objek, sedangkan Strategy Pattern memudahkan pergantian algoritma tanpa mengubah kelas yang menggunakannya.

Jika mengulang pengerjaan ini, saya akan menyusun skenario pengujian sejak awal implementasi agar kekurangan pengujian dapat diketahui lebih cepat.
