# Pertemuan 12 — Soal 1: Identifikasi Suara Hewan

Program Java berbasis **Object-Oriented Programming (OOP)** untuk menampilkan suara hewan berdasarkan pilihan pengguna (`Kucing` atau `Anjing`). Program ini mencontohkan bagaimana satu referensi kelas induk dapat menjalankan perilaku berbeda saat *runtime* sekaligus menangani kesalahan input pengguna.

## Konsep OOP yang Diterapkan
- **Inheritance (`extends`)**: `Kucing` dan `Anjing` mewarisi kelas induk `Hewan` sehingga berada dalam satu hierarki tipe data.
- **Method Overriding (`@Override`)**: Method `suara()` milik `Hewan` ditimpa di `Kucing` dan `Anjing` agar menghasilkan bunyi khas masing-masing.
- **Polymorphism**: Variabel `hewanPilihan` bertipe `Hewan` menampung objek `new Kucing()` atau `new Anjing()`, lalu pemanggilan `hewanPilihan.suara()` dipilih secara dinamis saat program berjalan.
- **Exception Handling (`try-catch-finally`)**: Menangkap `InputMismatchException` jika pengguna memasukkan selain bilangan bulat, serta menutup `Scanner` di blok `finally`.

## Struktur File
- `Hewan.java`: Kelas induk (`superclass`) yang mendefinisikan method default `suara()`.
- `Kucing.java`: Subclass `Hewan` yang meng-override `suara()` menjadi `"Miawww"`.
- `Anjing.java`: Subclass `Hewan` yang meng-override `suara()` menjadi `"Guk Gukkkk"`.
- `Main.java`: Kelas utama berisi `main()` untuk membaca input, memilih objek hewan, menampilkan output, dan menangani error.

## Penjelasan Kode & Alur Eksekusi
1. **Kelas Induk (`Hewan.java`)**: Mendeklarasikan `public void suara()` yang mencetak `"Suara Hewan"`. Method ini menjadi kontrak dasar bagi seluruh turunan `Hewan`.
2. **Kelas Turunan (`Kucing.java` & `Anjing.java`)**: Keduanya memakai `extends Hewan` dan anotasi `@Override` pada `suara()`. Saat dipanggil lewat referensi `Hewan`, JVM akan menjalankan implementasi milik kelas objek aslinya (`"Miawww"` untuk `Kucing`, `"Guk Gukkkk"` untuk `Anjing`).
3. **Inisialisasi & Menu (`Main.java`)**: Program membuat objek `Scanner` untuk membaca input dari terminal, mencetak menu `1. Kucing` dan `2. Anjing`, lalu masuk ke blok `try`.
4. **Pembacaan Pilihan & Polymorphism**:
   - `input.nextInt()` membaca angka pilihan pengguna.
   - `Hewan hewanPilihan` dan `String namaHewan` disiapkan sebelum percabangan.
   - Jika `pilihan == 1`, `hewanPilihan` diisi `new Kucing()` dan `namaHewan` diisi `"Kucing"`; jika `pilihan == 2`, diisi `new Anjing()` dan `namaHewan` diisi `"Anjing"`.
   - Program mencetak nama hewan lalu memanggil `hewanPilihan.suara()`.
   - Jika angkanya bukan `1` atau `2`, program mencetak `"Pilihan tidak tersedia!"`.
5. **Penanganan Kesalahan & Pembersihan Resource**:
   - Jika input bukan integer (misalnya huruf atau simbol), `InputMismatchException` ditangkap di `catch` dan mencetak `"Terjadi kesalahan!"`.
   - Blok `finally` selalu dieksekusi—baik saat berhasil, gagal validasi, maupun terjadi exception—untuk memanggil `input.close()`.