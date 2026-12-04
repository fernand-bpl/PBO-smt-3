# Laporan Praktikum 6 — Pemrograman Berorientasi Objek (`ProjectFiks`)

Pada praktikum ini, program **Sistem Penyewaan Lapangan Badminton** dikembangkan dengan menerapkan konsep **Encapsulation** sehingga data dan logika terbagi ke beberapa *class* di dalam *package* `ProjectFiks`.

## Penerapan Encapsulation & Struktur Class
* **`APenyewa.java`**: Menyimpan atribut `private String nama` agar tidak diakses langsung dari luar *class*, serta menyediakan `setNama(...)` dan `getNama()` untuk mengatur dan mengambil data penyewa.
* **`BLapangan.java`**: Melindungi atribut `private String tipeLapangan` dan `private double hargaPerJam`, dilengkapi konstruktor berparameter `BLapangan(String tipeLapangan, double hargaPerJam)` serta *setter* dan *getter* masing-masing atribut.
* **`CPenyewaan.java`**: Mengenkapsulasi data transaksi (`lamaSewa`, `hargaAwal`, `totalHarga`, `diskon`) dengan akses `private`. Di dalamnya terdapat validasi pada `setLamaSewa(int lamaSewa)` (menolak nilai `<= 0` dengan mengaturnya ke `0`), method `hitungBiaya(double hargaPerJam)` untuk menghitung biaya, diskon 20% jika sewa lebih dari 3 jam, serta pembulatan dengan `Math.ceil`, dan *getter* untuk membaca hasil perhitungan.
* **`DMain.java`**: Berperan sebagai *driver class* yang menerima input pengguna, membuat objek `APenyewa`, `BLapangan`, dan `CPenyewaan`, menjalankan proses perhitungan, lalu mencetak struk menggunakan method *getter*.
