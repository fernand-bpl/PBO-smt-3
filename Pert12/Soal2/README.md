# Pertemuan 12 — Soal 2: Sistem Perhitungan Biaya Parkir

Program Java berbasis **Object-Oriented Programming (OOP)** untuk menghitung biaya parkir berdasarkan jenis kendaraan (`Motor`, `Mobil`, atau `Bus`) dan lama parkir dalam jam. Program ini dilengkapi perulangan validasi input, penanganan *exception* ganda, serta pencetakan struk parkir setelah data valid.

## Konsep OOP yang Diterapkan
- **Inheritance (`extends`)**: `Motor`, `Mobil`, dan `Bus` mewarisi kelas induk `Kendaraan` sehingga berbagi struktur atribut dan method.
- **Instance Initializer Block (`{ ... }`)**: Mengisi nilai awal `jenisKendaraan` dan `tarifPerJam` pada tiap *subclass* tanpa menggunakan *constructor* eksplisit.
- **Method Overriding (`@Override`)**: Setiap *subclass* menimpa method `hitungBiaya(int jam)` milik `Kendaraan`.
- **Polymorphism**: Variabel `kendaraan` bertipe `Kendaraan` menampung objek `Motor`, `Mobil`, atau `Bus` saat *runtime*, lalu memanggil `kendaraan.hitungBiaya(jam)`.
- **Exception Handling (`try - multi-catch - finally`)**: Menangani kesalahan tipe input (`InputMismatchException`), nilai/pilihan di luar aturan (`IllegalArgumentException`), serta mencetak penanda selesai di blok `finally`.

## Struktur File
- `Kendaraan.java`: Kelas induk dengan atribut `jenisKendaraan`, `tarifPerJam`, dan method `hitungBiaya(int jam)`.
- `Motor.java`: Subclass `Kendaraan` dengan tarif `Rp2000` per jam.
- `Mobil.java`: Subclass `Kendaraan` dengan tarif `Rp5000` per jam.
- `Bus.java`: Subclass `Kendaraan` dengan tarif `Rp10000` per jam.
- `Main.java`: Kelas utama berisi `main()` untuk menu interaktif, validasi, perhitungan biaya, cetak struk, dan penutupan `Scanner`.

## Penjelasan Kode & Alur Eksekusi
1. **Kelas Induk (`Kendaraan.java`)**: Menyimpan atribut `public` bawaan (`jenisKendaraan = "Kendaraan"`, `tarifPerJam = 0`) dan method `hitungBiaya(int jam)` yang menghitung `tarifPerJam * jam`.
2. **Kelas Turunan (`Motor.java`, `Mobil.java`, `Bus.java`)**: Masing-masing memakai blok inisialisasi instans `{ ... }` untuk menetapkan nama jenis dan tarif per jam (`2000`, `5000`, dan `10000`), lalu meng-override `hitungBiaya(int jam)`.
3. **Loop Interaktif (`while (true)` di `Main.java`)**: Program terus meminta input sampai seluruh validasi lolos dan struk berhasil dicetak (baru keluar lewat `break`).
4. **Pemilihan Kendaraan & Validasi Lama Parkir**:
   - `input.nextInt()` membaca pilihan `1`, `2`, atau `3` dan memetakannya ke objek `Motor`, `Mobil`, atau `Bus` lewat referensi `Kendaraan`.
   - Jika pilihan bukan `1`–`3`, program melempar `IllegalArgumentException("Pilihan jenis kendaraan tidak tersedia.")`.
   - Setelah membaca `jam`, jika `jam <= 0`, program melempar `IllegalArgumentException("Lama parkir harus lebih dari 0.")`.
5. **Perhitungan & Cetak Struk**: `kendaraan.hitungBiaya(jam)` menghitung total biaya, lalu program mencetak `STRUK PARKIR` (jenis kendaraan, tarif per jam, lama parkir, dan total biaya) sebelum `break`.
6. **Penanganan Error & `finally`**:
   - Jika input bukan angka, `InputMismatchException` mencetak pesan error dan memanggil `input.nextLine()` untuk membersihkan buffer `Scanner` agar tidak terjadi *infinite loop*.
   - Jika terjadi `IllegalArgumentException`, pesan error dari `e.getMessage()` ditampilkan lalu pengguna diminta mengulang input.
   - Blok `finally` selalu mencetak `"Proses pengecekan parkir selesai."` di tiap iterasi.
   - Setelah keluar dari loop, `input.close()` menutup `Scanner`.