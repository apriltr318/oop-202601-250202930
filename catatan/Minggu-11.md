# Catatan Minggu 11: Persistensi Data, DAO dan JDBC

## Yang saya kerjakan
Pada minggu ini saya mengimplementasikan akses database menggunakan JDBC dan pola Data Access Object (DAO). Saya melengkapi kelas `JdbcAsetDAO` untuk mengelola data aset dan `JdbcPeminjamanDAO` untuk mengelola data peminjaman. Database yang digunakan adalah PostgreSQL melalui Docker. Saya juga menjalankan pengujian menggunakan database secara langsung dan seluruh pengujian berhasil.

## Keputusan desain
Saya menggunakan satu tabel `aset` untuk menyimpan objek Ruang, Laptop, dan AlatLab. Kolom `jenis` digunakan sebagai pembeda, sedangkan atribut khusus masing-masing jenis disimpan pada kolom tersendiri. Saat membaca data, `JdbcAsetDAO` menggunakan `AsetFactory` untuk membentuk kembali objek sesuai jenisnya. Pada `JdbcPeminjamanDAO`, data peminjam diambil menggunakan JOIN, sedangkan data aset dimuat melalui `AsetDAO`.

## Kendala
Kendala yang saya temui adalah pengujian database sempat dilewati karena variabel lingkungan `DB_URL`, `DB_USER`, dan `DB_PASSWORD` belum terbaca oleh proses pengujian. Saya mengatasinya dengan memuat konfigurasi dari file `.env` ke environment PowerShell. Setelah itu, seluruh 10 pengujian DAO berhasil dijalankan tanpa error.

## Penggunaan AI
- Alat yang dipakai: ChatGPT.
- Bagian yang dibantu AI: Implementasi `JdbcAsetDAO`, `JdbcPeminjamanDAO`, dan penyusunan keputusan desain pada `docs/asumsi.md`.
- Prompt utama: "Bantu implementasikan DAO menggunakan JDBC dan PostgreSQL untuk kelas JdbcAsetDAO dan JdbcPeminjamanDAO. Gunakan PreparedStatement, try-with-resources, DataAksesException, dan AsetFactory sesuai struktur proyek."
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Implementasi disesuaikan dengan interface DAO, struktur tabel pada `sql/schema.sql`, serta model yang sudah tersedia pada proyek.
- Satu hal yang saya pahami lebih baik sekarang: DAO memisahkan proses akses database dari logika bisnis. Dengan JDBC, query dijalankan menggunakan PreparedStatement sehingga nilai input tidak digabungkan langsung ke perintah SQL.
