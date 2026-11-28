# Pertemuan 2 — Pemrograman Berorientasi Objek (PBO)

Repositori ini berisi dokumentasi teori dan implementasi program Java dari **Pertemuan 2** mata kuliah **Pemrograman Berorientasi Objek (PBO)**. Jika pada Pertemuan 1 nilai variabel masih ditulis statis di dalam kode (*hardcoded*), maka pada pertemuan ini fokus pembelajaran bergeser ke **interaksi input pengguna secara dinamis**, **penggunaan pustaka bawaan (`import`)**, **pembuatan method terpisah**, serta **fungsi pembulatan matematis**.

---

## Materi & Teori yang Dipelajari

### 1. Pernyataan `import` dan Pustaka Standar Java
Untuk menggunakan kelas bawaan Java yang berada di luar *package* aktif, digunakan kata kunci `import`:
* **`import java.util.Scanner;`**: Mengimpor kelas `Scanner` dari paket utilitas (`java.util`) untuk membaca masukan pengguna dari keyboard.
* **`import java.lang.Math;`**: Mengimpor kelas `Math` untuk operasi matematika (seperti `Math.PI` dan `Math.ceil()`). Secara teknis, paket `java.lang` sebenarnya sudah otomatis diimpor oleh Java, tetapi menuliskannya secara eksplisit membantu memperjelas kelas apa saja yang dipakai program.

### 2. Pengenalan Objek (*Object Instantiation*) melalui `Scanner`
Pertemuan ini memperkenalkan praktik awal OOP, yaitu **membuat objek dari sebuah kelas** menggunakan kata kunci `new`:
```java
Scanner input = new Scanner(System.in);
```
* `Scanner` adalah nama kelas (*blueprint*).
* `input` (atau `kbd`) adalah nama objek (*instance*) yang dibuat.
* `new Scanner(System.in)` memanggil *constructor* untuk menghubungkan objek ke *standard input* (keyboard).
* **Method pembacaan input sesuai tipe data**:
  * `nextInt()`: Membaca input bilangan bulat (`int`).
  * `nextDouble()`: Membaca input bilangan desimal (`double`).
* **Manajemen *Resource* (`close()`)**: Memanggil `input.close()` / `kbd.close()` di akhir program bertujuan menutup aliran input (*input stream*) agar tidak terjadi kebocoran memori atau *resource leak*.

### 3. Perbedaan `System.out.print()` dan `System.out.println()`
* **`System.out.print(...)`**: Mencetak teks tanpa pindah ke baris baru. Digunakan saat meminta input (seperti `"Masukkan Sisi = "`) agar pengguna dapat mengetik langsung di sebelah teks tersebut.
* **`System.out.println(...)`**: Mencetak teks lalu otomatis berpindah ke baris baru (*newline*). Digunakan untuk menampilkan hasil akhir agar tersusun rapi ke bawah.

### 4. Pembuatan dan Pemanggilan Method (*Modularisasi*)
Pada `LuasKubus.java`, logika perhitungan dipisahkan dari `main` ke dalam method tersendiri:
```java
static int luaskubus(int sisi) {
    return 6 * (sisi * 2);
}
```
Konsep teori yang dipelajari dari struktur ini:
* **`static`**: Menandakan method milik kelas (bukan milik objek), sehingga dapat langsung dipanggil di dalam `main` tanpa perlu membuat objek `LuasKubus` terlebih dahulu.
* **Tipe Pengembalian (*Return Type*) `int`**: Method ini wajib mengembalikan sebuah nilai bertipe `int` menggunakan kata kunci `return`.
* **Parameter `(int sisi)`**: Variabel masukan yang menerima nilai (*argument*) saat method dipanggil melalui `luaskubus(sisi)`.
* **Tujuan**: Memecah program menjadi bagian-bagian kecil yang terstruktur dan dapat dipanggil ulang (*reusable*).

### 5. Pembulatan ke Atas dengan `Math.ceil()`
* **`Math.ceil(double a)`** (*ceiling*) adalah method bawaan kelas `Math` yang membulatkan bilangan desimal **ke atas** menuju bilangan bulat terdekat, dan selalu mengembalikan tipe data `double` (misalnya `747.69...` menjadi `748.0`).
* Jika nilai yang dimasukkan bertipe `int` (seperti pada `LuasKubus`), Java melakukan *widening conversion* dari `int` ke `double`, sehingga hasil cetaknya tetap menampilkan `.0` di belakang angka.

---

## Struktur Direktori

```text
.
└── Pert2/
    ├── LuasKubus.java
    └── LuasPermukaanTabung.java
```

---

## Implementasi & Penjelasan Program

### 1. `LuasKubus.java`
Program ini menerima input panjang sisi kubus dari pengguna, memproses perhitungan melalui method terpisah `luaskubus()`, lalu menampilkan hasilnya.

* **Alur Program**:
  1. Membuat objek `Scanner` bernama `input` untuk menerima masukan keyboard.
  2. Meminta pengguna memasukkan nilai `sisi` bertipe `int` menggunakan `input.nextInt()`.
  3. Memanggil method `static int luaskubus(int sisi)` dengan mengirimkan nilai `sisi` sebagai argumen, lalu menyimpan nilai kembaliannya ke variabel `luas`.
  4. Menampilkan nilai sisi dan hasil perhitungan yang diproses dengan `Math.ceil(luas)`.
  5. Menutup objek `Scanner` dengan `input.close()`.
* **Penerapan Teori Utama**:
  * Pembuatan method `static` dengan parameter dan *return value*.
  * Input bilangan bulat (`nextInt()`) dan penutupan *resource* (`close()`).
* **Contoh Eksekusi Program**:
  ```text
  Masukkan Sisi = 5
  sisi = 5
  luas kubus = 60.0
  ```

---

### 2. `LuasPermukaanTabung.java`
Program ini menghitung luas permukaan tabung secara dinamis berdasarkan nilai jari-jari (`r`) dan tinggi (`t`) yang dimasukkan oleh pengguna.

* **Rumus Matematis**:
  $$L = 2 \times \pi \times r \times (r + t)$$
* **Alur Program**:
  1. Mendeklarasikan variabel `r` dan `t` bertipe `double`.
  2. Membuat objek `Scanner` bernama `kbd` untuk membaca input `r` dan `t` melalui `kbd.nextDouble()`.
  3. Menghitung luas permukaan dengan `2 * Math.PI * r * (r + t)` dan menyimpannya ke variabel `luas`.
  4. Menampilkan jari-jari, tinggi, hasil perhitungan asli (presisi penuh), serta hasil pembulatan ke atas menggunakan `Math.ceil(luas)`.
  5. Menutup objek `Scanner` dengan `kbd.close()`.
* **Penerapan Teori Utama**:
  * Input tipe data desimal (`nextDouble()`) dan kombinasi konstanta `Math.PI`.
  * Perbandingan langsung antara output nilai desimal mentah dan output yang dibulatkan ke atas dengan `Math.ceil()`.
* **Contoh Eksekusi Program**:
  ```text
  Masukkan Jari-jari: 7
  Masukkan Tinggi: 10
  Jari jari: 7.0
  Tinggi: 10.0
  Volume: 747.6990515543707
  Volume: 748.0
  ```

---

## Ringkasan Perbandingan Program

| File | Method Input | Struktur Logika | Fungsi `Math` | Fokus Pembelajaran |
| :--- | :--- | :--- | :--- | :--- |
| `LuasKubus.java` | `nextInt()` | Menggunakan method `static` terpisah (`luaskubus`) | `Math.ceil()` | Modularisasi method, parameter, *return value*, `Scanner` |
| `LuasPermukaanTabung.java` | `nextDouble()` | Langsung di dalam method `main` | `Math.PI`, `Math.ceil()` | Input ganda bertipe desimal, perbandingan nilai asli vs pembulatan |
