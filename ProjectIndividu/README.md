# Project Live Coding — Sistem Penyewaan Lapangan Badminton

Program simulasi penyewaan lapangan badminton berbasis konsol (*CLI*) dalam package `ProjectIndividu` yang menerapkan konsep inti Pemrograman Berorientasi Objek (PBO) secara terintegrasi.

---

## Materi & Konsep PBO yang Dipelajari

* **Arsitektur Multi-Kelas (*Separation of Concerns*)**: Memecah logika aplikasi menjadi 4 kelas sesuai tanggung jawabnya masing-masing (pelanggan, lapangan, transaksi, dan pengendali utama).
* **Enkapsulasi & Validasi Data**: Seluruh atribut menggunakan modifier `private` (*data hiding*). Method `setLamaSewa()` memvalidasi durasi agar bernilai positif (`> 0`), sedangkan `hargaAwal`, `diskon`, dan `totalHarga` bersifat *read-only* (tanpa *setter*) agar hasil kalkulasi tidak dapat diubah sembarangan.
* ***Hierarchical Inheritance* & `super()`**: Satu *superclass* (`BLapangan`) diwarisi oleh tiga *subclass* sejajar yang langsung mengisi spesifikasi lapangan ke konstruktor induk melalui kata kunci `super(...)`.
* **Kolaborasi Antar-Objek & `Math.ceil()`**: Objek saling bertukar data melalui method (`transaksi.hitungBiaya(lapangan.getHargaPerJam())`), disertai pembulatan nominal biaya dan diskon ke atas menggunakan `Math.ceil()`.

---

## Ringkasan Kelas

| File | Peran | Detail Singkat |
| :--- | :--- | :--- |
| `APenyewa.java` | Model Pelanggan | Menyimpan atribut `nama` dengan akses *getter* dan *setter*. |
| `BLapangan.java` | Model Induk & 3 Subkelas | Menyimpan `tipeLapangan`, `hargaPerJam`, dan `fasilitas`, serta mendefinisikan `LapanganBiasa`, `LapanganBagus`, dan `LapanganBagusBanget`. |
| `CPenyewaan.java` | Logika Transaksi | Memvalidasi `lamaSewa` dan menghitung biaya melalui `hitungBiaya()`. Memberikan diskon **20%** jika `lamaSewa > 3` jam. |
| `DMain.java` | *Driver Class* | Mengelola input pengguna (`Scanner`), memilih objek lapangan via *upcasting*, memicu perhitungan biaya, dan mencetak rincian struk. |

---

## Hierarki Subkelas `BLapangan`

* **`LapanganBiasa`**: Reguler — Rp 40.000/jam (*Lantai Standar & Kipas Angin*)
* **`LapanganBagus`**: VIP Karpet Vinyl — Rp 75.000/jam (*Karpet Vinyl, AC & Ruang Tunggu*)
* **`LapanganBagusBanget`**: VVIP Karpet Vinyl — Rp 90.000/jam (*Karpet Vinyl, AC & Ruang Tunggu, Sauna*)