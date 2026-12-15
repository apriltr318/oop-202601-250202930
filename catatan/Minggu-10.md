# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
Pada minggu ini saya mengimplementasikan dua design pattern, yaitu Factory dan Strategy. Pattern Factory diterapkan melalui kelas `AsetFactory` untuk membuat objek Ruang, Laptop, dan AlatLab berdasarkan jenis aset. Pattern Strategy diterapkan melalui kelas `LayananDenda` agar aturan perhitungan denda dapat ditentukan melalui konstruktor. Saya juga menambahkan 11 pengujian khusus untuk memastikan implementasi berjalan sesuai kebutuhan.

## Keputusan desain
Saya menggunakan Factory agar proses pembuatan objek aset berada dalam satu tempat sehingga kode lebih terstruktur. Untuk perhitungan denda, saya menggunakan Strategy dengan menerima objek `AturanDenda` melalui konstruktor. Dengan begitu, aturan denda dapat diganti tanpa harus mengubah kelas `LayananDenda`. Saya juga mempertahankan aturan bahwa peminjaman yang selesai tepat saat peminjaman berikutnya dimulai tidak dianggap bentrok, sesuai asumsi pada `docs/asumsi.md`.

## Kendala
Kendala yang saya temui adalah pengujian awal belum memenuhi jumlah minimal pengujian buatan sendiri. Hal tersebut terjadi karena jumlah metode pengujian pada package mahasiswa masih kurang. Saya mengatasinya dengan menambahkan pengujian untuk Factory, Strategy, serta perhitungan denda. Setelah itu, seluruh pengujian Minggu 1 sampai 10 berhasil dijalankan.

## Penggunaan AI
- Alat yang dipakai: ChatGPT.
- Bagian yang dibantu AI: Implementasi `AsetFactory`, `LayananDenda`, dan penyusunan pengujian pada `Minggu10MahasiswaTest`.
- Prompt utama: "Bantu implementasikan design pattern Factory dan Strategy pada proyek Aset-Pinjam, kemudian buatkan pengujian JUnit untuk menguji pembuatan objek aset, validasi input, dan strategi perhitungan denda."
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya memeriksa kembali kode dan menyesuaikannya dengan struktur package, constructor, serta aturan yang sudah digunakan pada proyek.
- Satu hal yang saya pahami lebih baik sekarang: Factory digunakan untuk memusatkan proses pembuatan objek, sedangkan Strategy memungkinkan perilaku atau algoritma diganti tanpa mengubah kelas yang menggunakannya.
