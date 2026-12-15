# Laporan Minggu 11: Persistensi Data, DAO dan JDBC

## 1. Tujuan dan Ruang Lingkup

Tujuan pengerjaan minggu ke-11 adalah menerapkan persistensi data menggunakan PostgreSQL dan JDBC serta memisahkan akses database dari logika bisnis menggunakan pola Data Access Object (DAO).

Ruang lingkup pengerjaan meliputi:
- Implementasi JdbcAsetDAO.
- Implementasi JdbcPeminjamanDAO.
- Penggunaan PreparedStatement untuk menjalankan perintah SQL.
- Penggunaan try-with-resources untuk mengelola resource database.
- Penanganan SQLException menggunakan DataAksesException.
- Pengujian operasi DAO menggunakan database PostgreSQL.

## 2. Desain

### a. JdbcAsetDAO

Kelas JdbcAsetDAO bertanggung jawab mengelola data pada tabel aset. Operasi yang disediakan meliputi menyimpan, mencari berdasarkan kode, mengambil seluruh aset, memperbarui, dan menghapus data.

Pemetaan objek menggunakan satu tabel aset. Kolom jenis digunakan untuk membedakan Ruang, Laptop, dan AlatLab. Saat membaca data dari database, kelas AsetFactory digunakan untuk membentuk objek sesuai jenis aset.

### b. JdbcPeminjamanDAO

Kelas JdbcPeminjamanDAO bertanggung jawab mengelola data peminjaman. Kelas ini menyediakan operasi untuk menyimpan peminjaman, mencari berdasarkan ID, dan memperbarui status.

Data peminjam diambil melalui JOIN dengan tabel peminjam. Untuk mendapatkan objek aset, kelas ini menggunakan AsetDAO yang diberikan melalui konstruktor.

### c. Keamanan dan Pengelolaan Koneksi

Seluruh perintah SQL menggunakan PreparedStatement agar input tidak digabungkan langsung ke dalam query. Pengelolaan Connection, PreparedStatement, dan ResultSet menggunakan try-with-resources. Jika terjadi SQLException, kesalahan dibungkus menggunakan DataAksesException.

## 3. Hasil Pengujian

Pengujian dilakukan menggunakan PostgreSQL yang dijalankan melalui Docker Compose.

Perintah pengujian:

.\scripts\uji.ps1 11

Hasil pengujian:
- Total pengujian: 81.
- Pengujian berhasil: 81.
- Failure: 0.
- Error: 0.
- Skipped: 0.
- Pengujian DAO Minggu 11: 10 tes berhasil.
- Status build: BUILD SUCCESS.

Pengujian DAO mencakup penyimpanan dan pencarian aset, pengambilan seluruh aset, pembaruan data, penghapusan, penanganan kode duplikat, keamanan input SQL, penyimpanan peminjaman, dan pembaruan status peminjaman.

**Bukti pengujian:** keluaran terminal dari perintah .\scripts\uji.ps1 11.

**Commit:** akan diisi setelah perubahan Minggu 11 di-commit dan di-push ke GitHub.

## 4. Keputusan dan Asumsi

Pemetaan hierarki aset menggunakan satu tabel aset dengan kolom jenis sebagai pembeda. Kolom atribut khusus seperti kapasitas, spesifikasi, nomor inventaris, laboratorium, dan tingkat risiko digunakan sesuai jenis aset.

Keputusan tersebut dicatat pada docs/asumsi.md bagian A-02.

## 5. Kendala dan Solusi

Kendala pertama adalah Docker Engine belum berjalan sehingga database PostgreSQL belum dapat dijalankan. Solusinya adalah membuka Docker Desktop dan menjalankan kembali Docker Compose.

Kendala kedua adalah variabel lingkungan database belum terbaca oleh proses pengujian. Solusinya adalah memuat konfigurasi DB_URL, DB_USER, dan DB_PASSWORD dari file .env ke environment PowerShell.

Setelah kedua kendala tersebut diatasi, seluruh pengujian DAO dapat dijalankan menggunakan PostgreSQL.

## 6. Refleksi

Dari pengerjaan minggu ini, saya lebih memahami cara menghubungkan aplikasi Java dengan PostgreSQL menggunakan JDBC. Saya juga memahami bahwa pola DAO membuat kode akses database lebih terpisah dari bagian logika bisnis.

Jika mengulang pengerjaan ini, saya akan memeriksa konfigurasi koneksi database dan variabel lingkungan sejak awal agar proses pengujian dapat berjalan lebih cepat.
