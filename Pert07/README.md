# Pertemuan 7 — Pemrograman Berorientasi Objek (PBO)

Repositori ini berisi dokumentasi teori dan implementasi program evaluasi (Quiz 1–3) dari **Pertemuan 7** mata kuliah **Pemrograman Berorientasi Objek (PBO)**. Fokus utama pertemuan ini adalah penerapan konsep inti **OOP (*Object-Oriented Programming*)** secara utuh, mulai dari pemisahan kelas model (*blueprint*) dan kelas utama (*driver*), penggunaan *constructor*, **enkapsulasi (*encapsulation*)**, validasi data melalui *setter* dan method bisnis, hingga integrasi objek ke dalam menu interaktif berbasis perulangan.

---

## Materi & Teori yang Dipelajari

### 1. Pemisahan Kelas Model (*Blueprint*) dan Kelas Utama (*Driver Class*)
Seluruh studi kasus di pertemuan ini menggunakan pola **dua file per program**:
* **Kelas Model (`Bagian1`)**: Berfungsi sebagai cetakan (*blueprint*) yang menyimpan atribut (data) dan method (perilaku) suatu entitas, tanpa memiliki method `main`.
* **Kelas Utama (`Bagian2`)**: Berisi `public static void main(String[] args)` yang bertugas membuat objek (*object instantiation*) dari kelas model menggunakan kata kunci `new`, mengelola input/output pengguna, serta memanggil method milik objek tersebut.

### 2. *Constructor* dan Kata Kunci `this`
* ***Constructor*** adalah method khusus yang namanya sama persis dengan nama kelas dan tidak memiliki tipe kembalian (*return type*). *Constructor* otomatis dieksekusi saat objek dibuat (`new ...`) untuk menginisialisasi nilai awal atribut.
* **Kata Kunci `this`**: Merujuk pada objek saat ini (*current instance*). Digunakan untuk membedakan antara **atribut kelas** dan **parameter method/constructor** yang memiliki nama identik (contoh: `this.judul = judul;`).

### 3. Enkapsulasi (*Encapsulation*) dan *Access Modifier*
Pada Pertemuan 7 terlihat transisi dari atribut tanpa pembatasan menuju enkapsulasi penuh:
* **Default / *Package-Private*** (`Quiz1Bagian1`): Atribut seperti `String judul;` masih dapat diakses langsung oleh kelas lain dalam *package* `Pert7`.
* **Enkapsulasi dengan `private`** (`Quiz2Bagian1` & `Quiz3Bagian1`): Seluruh atribut disembunyikan dengan *modifier* `private` (*data hiding*) agar tidak bisa diubah sembarangan dari luar kelas.
* ***Getter* dan *Setter***:
  * **Getter (`get...`)**: Method `public` untuk membaca nilai atribut `private` secara aman.
  * **Setter (`set...`)**: Method `public` untuk mengubah nilai atribut `private` dengan disertai aturan validasi.
  * **Atribut *Read-Only***: Pada `Quiz2Bagian1`, `Nim` dan `Nama` hanya memiliki *getter* tanpa *setter* sehingga nilainya tetap dan tidak dapat diubah setelah objek dibuat.

### 4. Validasi Data (*Data Integrity*) & Pemanggilan Method Internal
Enkapsulasi dipadukan dengan aturan logika agar objek selalu berada dalam kondisi valid:
* **Validasi di *Setter* dan *Constructor***:
  * `Quiz2Bagian1` memanggil `setNilaiTugas()`, `setNilaiUTS()`, dan `setnilaiUAS()` langsung dari dalam *constructor* agar batas nilai `0` sampai `100` (menggunakan operator logika AND `&&`) tetap terjaga sejak objek pertama kali dibuat.
  * `Quiz3Bagian1` memvalidasi `harga > 0` dan `stok >= 0` di *constructor*, serta memastikan penambahan/pembelian barang tidak bernilai negatif atau melebihi stok tersedia.
* **Pemanggilan Method antar Method dalam Satu Kelas**:
  * `tampilkanStatus()` memanggil `hitungNilaiAkhir()` di `Quiz2Bagian1`.
  * `jualBarang()` memanggil `hitungTotal(jumlah)` di `Quiz3Bagian1`.
  * Tujuannya mencegah duplikasi rumus (*Don't Repeat Yourself / DRY*).

### 5. Perubahan Status Objek (*State Mutation*) & Operator Penugasan Gabungan
Pada `Quiz3Bagian1`, objek menyimpan kondisi (*state*) yang berubah selama program berjalan:
* `this.stok += jumlah;` menambah jumlah stok saat restok.
* `this.stok -= jumlah;` mengurangi stok secara otomatis setiap kali transaksi pembelian berhasil.

### 6. Kontrol Alur Interaktif (`while`, `switch-case`, dan Validasi Tipe `Scanner`)
Pada `Quiz3Bagian2`, objek dijalankan dalam aplikasi menu berulang:
* **Perulangan `while (pilihan != 4)`**: Menjaga program tetap berjalan dan terus menampilkan menu hingga pengguna memilih opsi keluar (`4`).
* **Percabangan `switch - case`**: Memetakan angka pilihan menu (`1`–`4`) secara lebih terstruktur dibanding rangkaian `if - else if`, dilengkapi `break` agar eksekusi tidak jatuh ke `case` berikutnya serta `default` untuk angka di luar pilihan.
* **Pencegahan Error Input (`input.hasNextInt()`)**: Memeriksa apakah masukan keyboard benar-benar berupa bilangan bulat sebelum dibaca dengan `nextInt()`. Jika pengguna memasukkan huruf/simbol, cabang `else` menangkapnya dan `input.next()` membuang input salah tersebut dari buffer sehingga program tidak *crash* (`InputMismatchException`).
* **Escape Sequence (`\n` dan `\t`)**: Digunakan untuk merapikan baris baru dan perataan kolom (*tab*) pada tampilan konsol (`Quiz2Bagian2`).

---

## Struktur Direktori

```text
.
└── Pert7/
    ├── Quiz1Bagian1.java
    ├── Quiz1Bagian2.java
    ├── Quiz2Bagian1.java
    ├── Quiz2Bagian2.java
    ├── Quiz3Bagian1.java
    └── Quiz3Bagian2.java
```

---

## Implementasi & Penjelasan Program

### Quiz 1 — Manajemen Data Buku (Dasar Class, Object & Constructor)

#### 1. `Quiz1Bagian1.java` (Kelas Model Buku)
* **Atribut**: `judul` (`String`), `penulis` (`String`), dan `tahunTerbit` (`int`).
* **Constructor**: `Quiz1Bagian1(String judul, String penulis, int tahunTerbit)` mengisi seluruh atribut menggunakan `this`.
* **Method**: `tampilkankanInfo()` menampilkan detail buku ke konsol dengan format terstruktur.

#### 2. `Quiz1Bagian2.java` (Kelas Utama)
* Membuat dua objek berbeda dari satu cetakan kelas yang sama:
  * `buku1` → Judul `"IPS"`, Penulis `"Fernand"`, Tahun `2026`.
  * `buku2` → Judul `"Pendidikan Kewarganegaraan"`, Penulis `"Dims"`, Tahun `2022`.
* Memanggil `tampilkankanInfo()` pada masing-masing objek untuk membuktikan bahwa setiap objek menyimpan datanya sendiri secara independen.
* **Output**:
  ```text
  ===== Data Buku =====
  Judul           : IPS
  penulis         : Fernand
  Tahun Terbit    : 2026

  ===== Data Buku =====
  Judul           : Pendidikan Kewarganegaraan
  penulis         : Dims
  Tahun Terbit    : 2022
  ```

---

### Quiz 2 — Sistem Penilaian Mahasiswa (Enkapsulasi, Getter/Setter & Validasi)

#### 3. `Quiz2Bagian1.java` (Kelas Model Mahasiswa)
* **Atribut `private`**: `Nim` (`int`), `Nama` (`String`), `NilaiTugas`, `NilaiUTS`, dan `NilaiUAS` (`double`).
* **Validasi Nilai**: Setiap *setter* nilai mengecek rentang `0 <= nilai <= 100`. Jika di luar rentang, program mencetak pesan `"TIDAK VALID"` dan atribut mempertahankan nilai bawaan (`0.0`).
* **Rumus Nilai Akhir (`hitungNilaiAkhir()`)**:
  $$\text{Nilai Akhir} = (\text{Tugas} \times 30\%) + (\text{UTS} \times 30\%) + (\text{UAS} \times 40\%)$$
* **Status Kelulusan (`tampilkanStatus()`)**: Mengembalikan `"LULUS"` jika nilai akhir $\ge 60$, dan `"TIDAK LULUS"` jika di bawah `60`.

#### 4. `Quiz2Bagian2.java` (Kelas Utama)
* Menerima input interaktif dari pengguna (`Nama`, `NIM`, `NilaiTugas`, `NilaiUTS`, `NilaiUAS`) melalui `Scanner`. Pembacaan `nextLine()` diletakkan di awal untuk menghindari masalah sisa karakter *enter* (*newline buffer*) dari `nextInt()`.
* Membuat objek `mhs` dan mencetak seluruh laporan nilai menggunakan *getter* (`getNim()`, `getNama()`, dst.) serta method hasil olahan (`hitungNilaiAkhir()`, `tampilkanStatus()`).
* **Contoh Output**:
  ```text
  MASUKAN DATA MAHASISWA
  Masukan Nama Mahasiswa  : Fernand
  Masukan NIM Mahasasiswa : 20250801001
  Masukan Nilai Tugas Mahasiswa   : 85
  Masukan Nilai UTS       : 80
  Masukan Nilai UAS       : 90
  -- HASIL PENILAIAN MAHASISWA --
  NIM                     : 20250801001
  Nama                    : Fernand
  Nilai Tugas             : 85.0
  Nilai UTS               : 80.0
  Nilia UAS               : 90.0

  Nilai AKhir             : 85.5
  Status                  : LULUS
  ```

---

### Quiz 3 — Sistem Inventaris & Transaksi Toko (State Management & Menu Interaktif)

#### 5. `Quiz3Bagian1.java` (Kelas Model Barang)
* **Atribut `private`**: `kodeBarang`, `namaBarang`, `harga`, dan `stok`.
* **Validasi *Constructor***: Memastikan `harga` bernilai positif (`> 0`) dan `stok` tidak negatif (`>= 0`); jika tidak memenuhi syarat, nilai otomatis di-set ke `0`.
* **Operasi Bisnis**:
  * `tampilkanBarang()`: Menampilkan kode, nama, harga, dan sisa stok terkini.
  * `tambahStok(int jumlah)`: Menambahkan stok hanya jika `jumlah > 0`.
  * `hitungTotal(int jumlah)`: Menghitung subtotal (`harga * jumlah`).
  * `jualBarang(int jumlah)`:
    1. Menolak transaksi jika `jumlah <= 0` atau `jumlah > stok`.
    2. Menerapkan aturan diskon **10%** jika `subtotal >= 500000`.
    3. Mengurangi `this.stok` sesuai jumlah pembelian dan mencetak struk transaksi lengkap.

#### 6. `Quiz3Bagian2.java` (Kelas Utama / Menu CLI)
* Menginisialisasi objek barang `"KB01"` (`"Keyboard"`, harga `150000`, stok awal `10`).
* Menyediakan 4 menu dalam perulangan `while`: **Tampilkan Barang**, **Tambah Stok**, **Beli Barang**, dan **Keluar**.
* Melindungi pemilihan menu menggunakan `input.hasNextInt()` sehingga masukan non-angka ditangani secara aman tanpa menghentikan program secara paksa.
* **Contoh Output (Opsi 3 — Beli 4 Unit)**:
  ```text
  === MENU TOKO ===
  1. Tampilkan Barang
  2. Tambah Stok
  3. Beli Barang
  4. Keluar
  Pilih menu: 3
  Masukkan jumlah dibeli: 4

  === STRUK PEMBELIAN ===
  Nama Barang : Keyboard
  Harga       : Rp150000.0
  Jumlah      : 4
  Subtotal    : Rp600000.0
  Diskon 10   : Rp60000.0
  Total Bayar : Rp540000.0
  Sisa Stok   : 6
  Transaksi berhasil!
  ```

---

## Ringkasan Perbandingan Program

| Studi Kasus | Pasangan File | Enkapsulasi (`private`) | Sumber Data | Fokus Konsep PBO & Java |
| :--- | :--- | :--- | :--- | :--- |
| **Quiz 1** (Data Buku) | `Quiz1Bagian1` & `Quiz1Bagian2` | Belum (*default*) | Statis (*hardcoded*) | Pemisahan class model & driver, *constructor*, kata kunci `this`, multi-objek |
| **Quiz 2** (Nilai Mahasiswa) | `Quiz2Bagian1` & `Quiz2Bagian2` | Ya | Input `Scanner` (1x eksekusi) | *Data hiding*, *getter* & *setter*, validasi rentang nilai (`&&`), kalkulasi berbobot |
| **Quiz 3** (Toko & Stok) | `Quiz3Bagian1` & `Quiz3Bagian2` | Ya | Objek awal + menu `Scanner` berulang | Validasi stok & transaksi, diskon bersyarat, mutasi *state* (`+=`/`-=`), `while`, `switch-case`, `hasNextInt()` |