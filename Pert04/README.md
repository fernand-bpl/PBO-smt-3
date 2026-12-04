# Laporan Praktikum 4 — Pemrograman Berorientasi Objek

Repositori ini berisi catatan dan perbandingan kode program **Sistem Penyewaan Lapangan Badminton** sebelum dan sesudah implementasi materi Pertemuan 4.

## Perbandingan Sebelum vs. Sesudah Materi 4
* **Sebelum (`DuaTiga.java`)**: Seluruh proses—mulai dari mengambil input pengguna, memilih tipe lapangan, menghitung biaya sewa, menerapkan diskon, hingga mencetak struk—ditulis berurutan di dalam satu blok `main`. Cara ini cukup untuk program kecil, tetapi membuat `main` makin panjang saat fitur bertambah.
* **Sesudah (`LatihanLiveCode.java`)**: Program mulai memecah tugas ke dalam method terpisah (`public static`) dengan parameter yang jelas, sehingga bagian `main` lebih fokus mengatur alur utama program dan memanggil fungsi sesuai kebutuhannya.

## Apa Saja yang Ditambahkan pada Implementasi Materi 4?
* **Method `hitungTotalSewa(int lamaSewa, double hargaPerJam)`**: Menangani perhitungan dasar biaya sewa (`lamaSewa * hargaPerJam`) dan mengembalikan hasilnya (`return`) ke pemanggil. Jika rumus tarif dasar berubah di kemudian hari, perubahannya cukup dilakukan di satu tempat ini.
* **Method `tampilkanStruk(String nama, String tipe, int lama, double total)`**: Mengambil alih bagian pencetakan struk ke layar agar format tampilan rapi dan terpisah dari logika input maupun perhitungan.
* **Pemanggilan method di dalam `main`**: Nilai variabel seperti `lamaSewa`, `hargaPerJam`, `namaPenyewa`, `namaLapangan`, dan `totalHarga` dikirim sebagai argumen saat memanggil method, sementara aturan pemilihan lapangan (Reguler Rp 40.000/jam atau VIP Karpet Vinyl Rp 75.000/jam), diskon 20% untuk sewa lebih dari 3 jam, serta pembulatan ke atas dengan `Math.ceil` tetap dijalankan pada alur program.