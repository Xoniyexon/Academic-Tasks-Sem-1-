# CoreFit: Aplikasi Booking Lapangan & Manajemen Gym

CoreFit adalah aplikasi berbasis *Command Line Interface* (CLI) yang dibangun menggunakan bahasa pemrograman Java. Aplikasi ini dirancang untuk memfasilitasi proses penyewaan (booking) berbagai jenis lapangan olahraga serta mengelola sistem keanggotaan dan antrean pada fasilitas gym. Proyek ini dirancang untuk memenuhi tugas akhir mata kuliah Algoritma dan Programming di Universitas Multimedia Nusantara (UMN).

## Fitur Utama

### Modul Booking Lapangan
- **Reservasi Lapangan:** Mendukung penyewaan lapangan untuk olahraga Badminton, Basket, Futsal, Mini Soccer, dan Padel.
- **Manajemen Fasilitas Tambahan:** Pengguna dapat menambahkan opsi fasilitas tambahan (seperti bola atau kok) yang akan langsung terakumulasi ke total tagihan.
- **Validasi Waktu:** Sistem memvalidasi jam operasional (08.00 - 22.00) dan mencegah terjadinya bentrok jadwal (*double booking*) pada lapangan yang sama.
- **Pembatalan dan Pemulihan (Undo/Redo):** Menggunakan struktur data *Stack* (LIFO), pengguna dapat membatalkan pesanan serta mengembalikan (redo) pesanan yang baru saja dibatalkan.
- **Sistem Pembayaran:** Mendukung metode pembayaran menggunakan QRIS dan Cash (Tunai).
- **Riwayat Transaksi:** Menampilkan seluruh riwayat transaksi booking yang telah berhasil dilakukan.

### Modul Manajemen Gym
- **Manajemen Cabang:** Mengelola data untuk 3 cabang gym yang berbeda: Gym SMS, Gym QBig, dan Gym Alsut.
- **Pendaftaran & Keanggotaan:** Sistem pendaftaran member baru (paket Harian, Mingguan, Bulanan) lengkap dengan *generate* ID member unik secara otomatis.
- **Pencarian Member:** Menggunakan algoritma *Linear Search* untuk mencari data member berdasarkan Nama maupun ID.
- **Pengurutan Data (Sorting):** Menggunakan algoritma *Bubble Sort* untuk menampilkan daftar member secara terurut berdasarkan ID, Nama (A-Z), atau Sisa Hari keanggotaan.
- **Sistem Antrean (Waiting List):** Menggunakan struktur data *Queue* (FIFO) untuk mengelola antrean masuk member apabila kapasitas maksimal gym (3 orang) sudah terpenuhi.

## Implementasi Konsep Pemrograman
Proyek ini mengimplementasikan berbagai konsep fundamental *Computer Science*, meliputi:
- **Object-Oriented Programming (OOP):** Penerapan *Class & Objects*, *Inheritance*, *Polymorphism*, dan *Encapsulation*.
- **Data Structures:** Penggunaan *ArrayList* untuk penyimpanan data dinamis, *Stack* untuk riwayat pembatalan, dan *Queue* untuk *waiting list* gym.
- **Algorithms:** Implementasi algoritma *Searching* (Linear Search) dan *Sorting* (Bubble Sort).
- **Control Flow:** Penggunaan *Conditional Statements* (if-else, switch-case) dan *Looping* (for, while, do-while).

## Tim Pengembang
Pengembangan Proyek ini tidak dilakukan sendirian, melainkan melalui kerja sama tim:  
- Loise Fernando Tjhai
- Nicolas Wijaya
- Benaya Onesimus
- Centrino Gibran Sennova
- **Dickcent Ricardo**
