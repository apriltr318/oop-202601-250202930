# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan

Pada minggu ini, saya mengerjakan penerapan exception handling pada sistem peminjaman aset. Saya membuat beberapa exception khusus untuk menangani kondisi ketika jadwal peminjaman bentrok, kuota laptop sudah habis, dan perubahan status peminjaman tidak sesuai aturan. Saya juga melengkapi method `ubahStatus()` dan `ajukan()` agar proses peminjaman memiliki validasi sebelum data ditambahkan.

## Keputusan yang diambil

Saya menggunakan `AsetPinjamException` sebagai induk dari exception yang dibuat. Untuk perubahan status, saya menerapkan aturan perpindahan sesuai ketentuan bisnis. Jika status tujuan tidak sesuai, sistem akan menolak perubahan dan mempertahankan status sebelumnya.

Pada proses pengajuan, sistem memeriksa bentrok jadwal terlebih dahulu. Setelah itu, sistem menghitung jumlah laptop aktif yang sedang digunakan oleh peminjam. Peminjaman dengan status `DISETUJUI` dan `DIPINJAM` dihitung sebagai laptop aktif.

## Pengujian

Pengujian dilakukan menggunakan perintah `.\scripts\uji.ps1 9`. Hasilnya, seluruh 53 pengujian dari minggu 1 sampai minggu 9 berhasil dijalankan tanpa kegagalan maupun error.

## Kesimpulan

Melalui pengerjaan minggu ini, saya memahami cara menggunakan exception khusus untuk menangani kesalahan pada proses peminjaman. Validasi yang ditambahkan juga membantu menjaga agar perubahan status, jadwal, dan kuota peminjaman tetap mengikuti aturan yang telah ditentukan.
