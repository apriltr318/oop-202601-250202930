# Catatan Minggu 12: REST API Dasar dengan Spring Boot

## Yang saya kerjakan
Pada minggu ini saya mengimplementasikan REST API untuk pengelolaan aset menggunakan Spring Boot. Saya melengkapi kelas AsetService dan AsetController serta menghubungkannya dengan InMemoryAsetRepository. API menyediakan fitur membuat aset, melihat seluruh aset, mencari aset berdasarkan kode, dan menghapus aset. Saya juga melengkapi penanganan exception agar kesalahan dapat menghasilkan respons HTTP yang sesuai.

## Keputusan desain
Saya memisahkan tanggung jawab menjadi tiga bagian, yaitu Controller, Service, dan Repository. Controller bertugas menerima request HTTP dan mengirimkan response, sedangkan Service menangani proses pembuatan serta pengelolaan aset. Pembuatan objek menggunakan AsetFactory dari modul Core. Atribut request dipetakan berdasarkan jenis aset, sehingga hanya atribut yang diperlukan oleh jenis tersebut yang dikirim ke Factory. Atribut wajib yang tidak diisi akan ditolak.

## Kendala
Selama implementasi, saya menemukan peringatan pemeriksaan format file karena terdapat baris kosong berlebih pada GlobalExceptionHandler. Saya memperbaikinya dengan merapikan akhir file. Setelah itu, pemeriksaan git diff --check bersih dan seluruh pengujian Minggu 1 sampai 12 berhasil dijalankan.

## Penggunaan AI
- Alat yang dipakai: ChatGPT.
- Bagian yang dibantu AI: Implementasi AsetService, AsetController, dan GlobalExceptionHandler.
- Prompt utama: "Bantu implementasikan REST API pengelolaan aset menggunakan Spring Boot dengan pola Controller, Service, dan Repository. Gunakan AsetFactory dari modul Core untuk membuat objek dan sesuaikan endpoint dengan ketentuan tugas Minggu 12."
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya menyesuaikan implementasi dengan struktur kelas, interface repository, request, response, dan pengujian yang sudah disediakan pada proyek.
- Satu hal yang saya pahami lebih baik sekarang: REST API memisahkan penerimaan request, proses aplikasi, dan penyimpanan data melalui Controller, Service, dan Repository. Setiap lapisan memiliki tanggung jawab yang berbeda.
