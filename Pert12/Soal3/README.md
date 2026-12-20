# Pertemuan 12 — Soal 3: Sistem Perhitungan Biaya Pengiriman

Program Java berbasis **Object-Oriented Programming (OOP)** untuk menghitung biaya pengiriman barang berdasarkan layanan (`Reguler`, `Express`, atau `Express Premium`) dan berat barang (`1`–`50` kg). Program ini mendukung banyak transaksi dalam satu sesi, merekap jumlah transaksi berhasil serta total pendapatan, dan menangani berbagai *exception*.

## Konsep OOP yang Diterapkan
- **Multilevel Inheritance (`extends`)**: `Reguler` dan `Express` mewarisi `Pengiriman`, lalu `ExpressPremium` mewarisi `Express`.
- **Instance Initializer Block (`{ ... }`)**: Mengisi `namaLayanan` dan `tarifPerKg` di tiap *subclass* tanpa menggunakan *constructor* eksplisit.
- **Method Overriding (`@Override`)**: Setiap *subclass* menimpa `getBiayaTambahan()` dan `hitungBiaya(int berat)` sesuai aturan layanannya.
- **Polymorphism & Array of Objects**: Array `Pengiriman[] daftarLayanan` menyimpan instance `Reguler`, `Express`, dan `ExpressPremium` untuk dipilih secara dinamis.
- **Exception Handling (`try - multi-catch - finally`)**: Menangani kesalahan tipe input (`InputMismatchException`), pilihan di luar indeks array (`ArrayIndexOutOfBoundsException`), serta validasi berat (`Exception`).

## Struktur File
- `Pengiriman.java`: Kelas induk dengan atribut `namaLayanan`, `berat`, `tarifPerKg`, method `getBiayaTambahan()`, dan validasi batas berat di `hitungBiaya(int berat)`.
- `Reguler.java`: Subclass `Pengiriman` dengan tarif `Rp10000`/kg dan biaya tambahan `Rp0`.
- `Express.java`: Subclass `Pengiriman` dengan tarif `Rp20000`/kg dan biaya tambahan `Rp5000`.
- `ExpressPremium.java`: Subclass `Express` dengan tarif `Rp20000`/kg dan biaya ekstra `Rp10000` (total biaya tambahan `Rp15000`).
- `Main.java`: Kelas utama berisi `main()` untuk menu transaksi berulang, cetak struk, rekap pendapatan, dan penanganan error.

## Penjelasan Kode & Alur Eksekusi
1. **Kelas Induk (`Pengiriman.java`)**: Menyimpan atribut `public` dan method `getBiayaTambahan()` (default `0`). Di `hitungBiaya(int berat)`, program mengecek `berat < 1` dan `berat > 50` lalu melempar `Exception` jika di luar rentang, kemudian mengembalikan `berat * tarifPerKg`.
2. **Hierarki Layanan (`Reguler.java`, `Express.java`, `ExpressPremium.java`)**:
   - `Reguler` menetapkan tarif `10000` dan biaya tambahan `0`.
   - `Express` menetapkan tarif `20000` dan `biayaTambahan = 5000`, lalu menjumlahkan `super.hitungBiaya(berat) + getBiayaTambahan()`.
   - `ExpressPremium` memperluas `Express` dengan `biayaExtraPremium = 10000`, sehingga `getBiayaTambahan()` mengembalikan `super.getBiayaTambahan() + biayaExtraPremium` (`15000`) dan `hitungBiaya(berat)` menambahkan `biayaExtraPremium` di atas hasil `super.hitungBiaya(berat)`.
3. **Inisialisasi Rekap & Loop Transaksi (`Main.java`)**: Program menyiapkan `daftarLayanan`, `jumlahTransaksiBerhasil`, dan `totalPendapatan`, lalu masuk ke `while (true)`.
4. **Menu & Keluar Program**:
   - Pengguna memilih `1` (Reguler), `2` (Express), `3` (Express Premium), atau `0` (Keluar).
   - Jika memilih `0`, program mencetak jumlah transaksi berhasil, total pendapatan, pesan penutup, lalu keluar dari loop dengan `break`.
5. **Pemilihan Layanan, Input & Cetak Struk**:
   - `daftarLayanan[pilihan - 1]` mengambil objek layanan yang dipilih.
   - Program membaca `namaPelanggan` dan `berat`, lalu memanggil `layananDipilih.hitungBiaya(berat)`.
   - Jika valid, program mencetak `STRUK PENGIRIMAN`, menandai `"Transaksi berhasil."`, serta menambah `jumlahTransaksiBerhasil` dan `totalPendapatan`.
6. **Penanganan Error & `finally`**:
   - `InputMismatchException` mencetak `"Berat barang harus berupa bilangan bulat."` dan `"Transaksi gagal."`, lalu membersihkan buffer `Scanner`.
   - `ArrayIndexOutOfBoundsException` muncul jika pilihan di luar `0`–`3` (misalnya `4` atau `-1`) dan mencetak `"Pilihan layanan tidak tersedia."`.
   - `Exception` menangkap pesan validasi berat dari `Pengiriman.hitungBiaya(berat)`.
   - Blok `finally` selalu mencetak `"Proses transaksi selesai."` di tiap iterasi, dan `input.close()` dipanggil setelah loop selesai.