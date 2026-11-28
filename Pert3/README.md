# Pertemuan 3 — Pemrograman Berorientasi Objek (PBO)

Repositori ini berisi dokumentasi teori dan implementasi program Java dari **Pertemuan 3** mata kuliah **Pemrograman Berorientasi Objek (PBO)**. Jika pada Pertemuan 1 dan 2 program hanya berjalan lurus dari atas ke bawah (*sequential*), maka pada pertemuan ini fokus pembelajaran masuk ke **struktur kontrol percabangan (*decision making*)**, **operator perbandingan**, **operator modulo**, serta **validasi input sederhana**.

---

## Materi & Teori yang Dipelajari

### 1. Struktur Kontrol Percabangan (*Conditional Statements*)
Percabangan memungkinkan program mengambil keputusan dan menjalankan blok kode yang berbeda berdasarkan hasil evaluasi suatu **ekspresi boolean** (`true` atau `false`). Pada pertemuan ini dipelajari dua pola percabangan utama:

* **Percabangan Dua Kondisi (`if - else`)** — *diterapkan di `Soal1`, `Soal2`, `Soal3`*
  Digunakan saat hanya ada dua kemungkinan hasil. Jika kondisi di dalam `if` bernilai `true`, blok `if` dieksekusi; jika `false`, program otomatis menjalankan blok `else`.
  ```java
  if (kondisi) {
      // dieksekusi jika kondisi true
  } else {
      // dieksekusi jika kondisi false
  }
  ```

* **Percabangan Majemuk / Bertingkat (`if - else if - else`)** — *diterapkan di `Soal4`*
  Digunakan ketika terdapat lebih dari dua kemungkinan kondisi. Java memeriksa setiap kondisi secara berurutan dari atas ke bawah. Begitu satu kondisi bernilai `true`, blok tersebut dijalankan dan kondisi di bawahnya dilewati. Blok `else` terakhir bertindak sebagai jalur cadangan (*fallback*) apabila tidak ada satu pun kondisi yang terpenuhi.

### 2. Operator Relasional (Perbandingan)
Operator relasional membandingkan dua nilai dan selalu menghasilkan tipe data boolean (`true` atau `false`) yang menjadi syarat dalam blok `if`:

| Operator | Arti | Contoh di Program | Keterangan |
| :--- | :--- | :--- | :--- |
| `>` | Lebih besar dari | `a > b` (`Soal1`) | Bernilai `true` hanya jika `a` benar-benar lebih besar dari `b` |
| `==` | Sama dengan | `bilangan % 2 == 0` (`Soal2`), `kode == 0` (`Soal4`) | Memeriksa kesetaraan nilai |
| `>=` | Lebih besar atau sama dengan | `totalPembelian >= 100000` (`Soal3`) | Nilai batas (`100000`) ikut dihitung memenuhi syarat (*inklusif*) |

> **Catatan Teori (`=` vs `==`)**: Tanda `=` tunggal adalah **operator penugasan (*assignment*)** untuk mengisi nilai ke variabel (contoh: `kode = ctk.nextInt();`), sedangkan `==` adalah **operator perbandingan** untuk mengecek apakah dua nilai sama.

### 3. Operator Aritmatika Modulo (`%`)
Operator modulo (`%`) menghasilkan **sisa hasil pembagian** dari dua bilangan bulat.
* Pada `Soal2`, ekspresi `bilangan % 2 == 0` menguji apakah suatu angka habis dibagi `2`:
  * Jika sisa bagi adalah `0` → bilangan **GENAP** (contoh: `8 % 2 = 0`).
  * Jika sisa bagi bukan `0` (`1` atau `-1`) → bilangan **GANJIL** (contoh: `7 % 2 = 1`).
* Ekspresi ini juga memperlihatkan **prioritas operator (*operator precedence*)**: operator aritmatika `%` dieksekusi lebih dahulu sebelum operator perbandingan `==`.

### 4. Validasi Input Sederhana (*Fallback Handling*)
Pada `Soal4`, program membatasi rentang kode hari dari `0` sampai `6`. Blok `else` paling akhir menangkap seluruh masukan di luar rentang tersebut (misalnya angka negatif atau angka `7` ke atas) dan menampilkan pesan `"Kode yang dimasukkan tidak valid"`. Ini adalah teknik dasar untuk mencegah program menghasilkan keluaran kosong atau membingungkan saat menerima input di luar aturan.

### 5. Praktik Penulisan Variabel dan Manajemen `Scanner`
* **Deklarasi Multi-Variabel**: Mendeklarasikan lebih dari satu variabel bertipe sama dalam satu baris (`int a, b;` pada `Soal1`).
* **Konvensi *camelCase***: Penamaan variabel multi-kata diawali huruf kecil lalu huruf kapital pada kata berikutnya (`totalPembelian` pada `Soal3`) sesuai standar penulisan kode Java.
* **Penutupan *Resource***: Konsisten memanggil `ctk.close()` di akhir setiap program untuk menutup aliran input `Scanner`.

---

## Struktur Direktori

```text
.
└── Pert3/
    ├── Soal1.java
    ├── Soal2.java
    ├── Soal3.java
    └── Soal4.java
```

---

## Implementasi & Penjelasan Program

### 1. `Soal1.java` — Menentukan Bilangan Terbesar
Membandingkan dua bilangan bulat dari input pengguna dan menampilkan nilai yang lebih besar.

* **Alur Program**:
  1. Meminta dua input bilangan bulat (`a` dan `b`) melalui `Scanner`.
  2. Mengecek kondisi `if (a > b)`.
  3. Jika benar, mencetak `a` sebagai bilangan terbesar; jika salah (termasuk ketika `a == b`), mencetak `b`.
* **Penerapan Teori**: Deklarasi multi-variabel (`int a, b;`), percabangan `if - else`, dan operator perbandingan `>`.
* **Contoh Output**:
  ```text
  Masukkan bilangan pertama : 12
  Masukkan bilangan kedua : 25
  Bilangan terbesar adalah 25
  ```

---

### 2. `Soal2.java` — Cek Bilangan Genap atau Ganjil
Menentukan apakah sebuah bilangan bulat termasuk kategori genap atau ganjil.

* **Alur Program**:
  1. Membaca satu angka bulat ke variabel `bilangan`.
  2. Menghitung sisa bagi dengan `2` menggunakan `bilangan % 2` lalu membandingkannya dengan `0`.
  3. Jika `0`, mencetak `GENAP`; selain itu mencetak `GANJIL`.
* **Penerapan Teori**: Kombinasi operator modulo (`%`) dengan operator kesetaraan (`==`) di dalam struktur `if - else`.
* **Contoh Output**:
  ```text
  Masukkan bilangan : 9
  9 adalah bilangan GANJIL
  ```

---

### 3. `Soal3.java` — Penentuan Kelayakan Diskon Belanja
Mengecek apakah total nominal pembelian pelanggan memenuhi syarat minimum Rp100.000 untuk memperoleh diskon.

* **Alur Program**:
  1. Membaca nilai `totalPembelian` bertipe `int`.
  2. Mengevaluasi kondisi batas minimum `totalPembelian >= 100000`.
  3. Menampilkan pesan berhak diskon jika memenuhi syarat, atau pesan tidak mendapat diskon jika di bawah batas minimum.
* **Penerapan Teori**: Operator batas inklusif `>=` (pembelian tepat `100000` tetap mendapat diskon), penamaan variabel *camelCase*, dan logika aturan bisnis sederhana (*business rule*).
* **Contoh Output**:
  ```text
  Masukkan total pembelian : Rp 120000
  Selamat! Anda mendapatkan diskon.
  ```

---

### 4. `Soal4.java` — Konversi Kode Angka (0–6) ke Nama Hari
Mengubah kode angka `0` hingga `6` menjadi nama hari (`Minggu` sampai `Sabtu`) disertai penanganan input tidak valid.

* **Alur Program**:
  1. Membaca nilai `kode` bertipe `int`.
  2. Memeriksa nilai `kode` secara berurutan mulai dari `0` (Minggu) hingga `6` (Sabtu) menggunakan rangkaian `if - else if`.
  3. Jika input tidak cocok dengan angka `0`–`6`, blok `else` dijalankan untuk menampilkan pesan error validasi.
* **Penerapan Teori**: Percabangan majemuk (`if - else if - else`), perbandingan kesetaraan berulang (`==`), dan validasi rentang input.
* **Contoh Output**:
  ```text
  Masukkan kode hari (0-6) : 3
  Hari Rabu
  ```
  ```text
  Masukkan kode hari (0-6) : 9
  Kode yang dimasukkan tidak valid
  ```

---

## Ringkasan Perbandingan Program

| File | Jenis Percabangan | Operator Utama | Kondisi Uji | Kasus Penggunaan |
| :--- | :--- | :--- | :--- | :--- |
| `Soal1.java` | `if - else` | `>` | `a > b` | Membandingkan dua bilangan untuk mencari nilai terbesar |
| `Soal2.java` | `if - else` | `%`, `==` | `bilangan % 2 == 0` | Klasifikasi bilangan genap atau ganjil |
| `Soal3.java` | `if - else` | `>=` | `totalPembelian >= 100000` | Pengecekan syarat minimum diskon belanja |
| `Soal4.java` | `if - else if - else` | `==` | `kode == 0` s.d. `kode == 6` | Pemetaan kode ke nama hari + validasi input |