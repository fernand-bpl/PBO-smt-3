# Pertemuan 1 — Pemrograman Berorientasi Objek (PBO)

Repositori ini berisi kumpulan program dasar Java dari **Pertemuan 1** mata kuliah **Pemrograman Berorientasi Objek (PBO)**. Fokus utama pada pertemuan ini adalah pengenalan struktur dasar program Java, deklarasi variabel, penggunaan tipe data primitif, operasi aritmatika, serta menampilkan hasil perhitungan ke konsol.

---

## Struktur Direktori

Semua file berada di dalam satu package bernama `Pert1`:

```text
.
└── Pert1/
    ├── KelilingLingkaran.java
    ├── LuasPersegiPanjang.java
    └── LuasSegitiga.java
```

---

## Konsep Dasar yang Diterapkan

* **`package Pert1;`**: Mengelompokkan seluruh kelas ke dalam satu ruang lingkup (*namespace*) yang sama agar struktur proyek terorganisasi rapi.
* **`public class ...`**: Mendefinisikan kelas sebagai unit utama dalam Java. Nama kelas harus sama persis dengan nama filenya (case-sensitive).
* **`public static void main(String[] args)`**: Titik masuk utama (*entry point*) yang pertama kali dieksekusi oleh JVM (*Java Virtual Machine*) saat program dijalankan.
* **Tipe Data Primitif**:
  * `int`: Menyimpan bilangan bulat (tanpa koma).
  * `double`: Menyimpan bilangan desimal (*floating-point*) dengan presisi tinggi.
* **`Math.PI`**: Konstanta bawaan dari kelas `java.lang.Math` yang menyimpan nilai pi ($\pi \approx 3.141592653589793$).
* **`System.out.println(...)`**: Mencetak teks dan nilai variabel ke layar konsol disertai baris baru (*newline*).

---

## Penjelasan Detail Program

### 1. `KelilingLingkaran.java`
Program ini menghitung keliling lingkaran berdasarkan nilai jari-jari yang sudah ditentukan.

* **Rumus Matematis**:
  $$K = 2 \times \pi \times r$$
* **Alur Program**:
  1. Mendeklarasikan variabel `r` bertipe `double` dengan nilai `7`.
  2. Menghitung keliling menggunakan konstanta presisi tinggi `Math.PI` melalui ekspresi `2 * Math.PI * r`, lalu menyimpannya ke variabel `keliling` (`double`).
  3. Menampilkan nilai jari-jari dan hasil perhitungan keliling ke konsol.
* **Alasan Pemilihan Tipe Data**: Menggunakan `double` karena nilai `Math.PI` berupa bilangan desimal sehingga hasil perhitungan tetap akurat dan tidak terpotong.
* **Output Program**:
  ```text
  Jari-jari = 7.0
  Keliling Lingkaran = 43.982297150257104
  ```

---

### 2. `LuasPersegiPanjang.java`
Program ini menghitung luas bangun datar persegi panjang dari nilai panjang dan lebar.

* **Rumus Matematis**:
  $$L = \text{panjang} \times \text{lebar}$$
* **Alur Program**:
  1. Mendeklarasikan variabel `panjang = 8` dan `lebar = 4` menggunakan tipe data `int`.
  2. Mengalikan `panjang * lebar` dan menyimpan hasilnya ke dalam variabel `luas` (`int`).
  3. Mencetak hasil luas persegi panjang ke konsol.
* **Alasan Pemilihan Tipe Data**: Menggunakan `int` karena seluruh nilai masukan berupa bilangan bulat dan operasi perkalian antar bilangan bulat selalu menghasilkan bilangan bulat.
* **Output Program**:
  ```text
  Luas Persegi Panjang = 32
  ```

---

### 3. `LuasSegitiga.java`
Program ini menghitung luas segitiga berdasarkan panjang alas dan tinggi.

* **Rumus Matematis**:
  $$L = \frac{\text{alas} \times \text{tinggi}}{2}$$
* **Alur Program**:
  1. Mendeklarasikan variabel `alas = 10` dan `tinggi = 5` bertipe `double`.
  2. Menghitung luas dengan ekspresi `(alas * tinggi) / 2`. Tanda kurung memastikan operasi perkalian dieksekusi lebih dulu sebelum dibagi `2`.
  3. Menampilkan hasil akhir luas segitiga ke konsol.
* **Alasan Pemilihan Tipe Data**: Menggunakan `double` agar aman dari kehilangan angka desimal (*integer division*). Jika suatu saat `alas` dan `tinggi` bernilai ganjil (misalnya `5` dan `3`), hasilnya tetap akurat (`7.5`), bukan dibulatkan menjadi `7`.
* **Output Program**:
  ```text
  Luas Segitiga = 25.0
  ```

---

## Ringkasan Perbandingan Program

| File | Variabel Input | Tipe Data | Rumus di Kode | Hasil Output |
| :--- | :--- | :--- | :--- | :--- |
| `KelilingLingkaran.java` | `r = 7` | `double` | `2 * Math.PI * r` | `43.982297150257104` |
| `LuasPersegiPanjang.java` | `panjang = 8`, `lebar = 4` | `int` | `panjang * lebar` | `32` |
| `LuasSegitiga.java` | `alas = 10`, `tinggi = 5` | `double` | `(alas * tinggi) / 2` | `25.0` |