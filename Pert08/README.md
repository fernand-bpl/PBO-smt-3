# Pertemuan 8 — Pemrograman Berorientasi Objek (PBO)

Repositori ini berisi dokumentasi teori dan implementasi program Java dari **Pertemuan 8** mata kuliah **Pemrograman Berorientasi Objek (PBO)**. Setelah mempelajari dasar kelas, objek, dan enkapsulasi pada pertemuan sebelumnya, pertemuan ini membahas pilar inti OOP berikutnya, yaitu ***Inheritance* (Pewarisan)** beserta kelima jenis polanya di Java, penggunaan `interface`, operator `instanceof`, hingga penerapannya pada studi kasus interaktif (Quiz 1–3).

---

## Materi & Teori yang Dipelajari

### 1. Konsep Dasar *Inheritance* (Pewarisan) & Relasi *IS-A*
***Inheritance*** adalah mekanisme OOP di mana sebuah kelas baru mewarisi atribut (variabel) dan perilaku (method) dari kelas yang sudah ada menggunakan kata kunci **`extends`**.
* ***Superclass* (*Parent* / Kelas Induk)**: Kelas yang mewariskan atribut dan method (contoh: `PBO`, `Employee`, `Fruits`, `Person`).
* ***Subclass* (*Child* / Kelas Turunan)**: Kelas yang menerima warisan sekaligus dapat menambahkan atribut atau method spesifik miliknya sendiri (contoh: `Lecturer`, `Apple`, `Student`).
* **Relasi *IS-A***: Pewarisan merepresentasikan hubungan "adalah bagian dari", misalnya `Student` *IS-A* `Person`, dan `Mars` *IS-A* `Tata_surya`.
* **Tujuan Utama (*Code Reusability*)**: Menghindari penulisan ulang atribut dan method yang sama di banyak kelas sehingga kode lebih ringkas, terstruktur, dan mudah dikembangkan.

### 2. Lima Jenis *Inheritance* dalam Java
Pada pertemuan ini dipelajari seluruh pola pewarisan yang diterapkan di Java:

1. ***Single Inheritance*** (`SingleInheritance.java`)
   Satu *subclass* mewarisi langsung dari satu *superclass* (`One` → `Two`).
2. ***Multilevel Inheritance*** (`MultilevelInheritance.java`)
   Pewarisan berantai lebih dari satu tingkat (`Satu` → `Dua` → `Tiga`). Kelas paling bawah mewarisi fitur dari kelas induk langsung maupun kelas kakeknya (*grandparent*).
3. ***Hierarchical Inheritance*** (`HierarchicalInheritance.java`, `Quiz1`, `Quiz2`, `Quiz3`)
   Satu *superclass* diwarisi oleh dua atau lebih *subclass* secara sejajar (contoh: `Employee` → `Lecturer` dan `Staff`). Masing-masing *subclass* berbagi warisan induk tetapi tidak saling mewarisi satu sama lain.
4. ***Hybrid Inheritance*** (`Bulan` / `Tata_surya`)
   Kombinasi dari dua atau lebih jenis pewarisan dalam satu hierarki—di sini menggabungkan *Hierarchical Inheritance* (`Tata_surya` → `Bumi` & `Mars`) dengan *Single/Multilevel Inheritance* (`Bumi` → `Bulan`).
5. ***Multiple Inheritance* melalui `interface`** (`Language`)
   Java **tidak mengizinkan** sebuah kelas mewarisi lebih dari satu kelas menggunakan `extends` (untuk menghindari ambiguitas pemanggilan method yang dikenal sebagai *Diamond Problem*). Sebagai gantinya, Java mendukung *multiple inheritance* dengan mengombinasikan `extends` (mewarisi satu kelas) dan `implements` (mengimplementasikan satu atau lebih `interface`).

### 3. `interface`, `implements`, dan Anotasi `@Override`
Dipraktikkan pada kelas `Language`:
* **`interface`**: Kontrak/cetak biru abstrak yang berisi deklarasi method tanpa isi (*abstract method*), seperti `public void connectServer();` pada `interface Backend`.
* **`implements`**: Kata kunci agar sebuah kelas mengadopsi kontrak dari `interface` dan **wajib** menuliskan implementasi isi method-nya.
* **`@Override`**: Anotasi untuk menandai bahwa method tersebut mengimplementasikan atau menimpa method dari `interface`/*superclass*. Compiler akan memberi peringatan jika nama atau parameter method tidak cocok.

### 4. Operator `instanceof`
Dipraktikkan pada kelas `Bulan`:
* Operator `instanceof` menguji apakah suatu objek merupakan hasil instansiasi dari kelas tertentu atau turunan dari *superclass* tertentu, lalu mengembalikan nilai boolean (`true` atau `false`).
* Contoh: `m instanceof Tata_surya` bernilai `true` meskipun `m` dibuat dari `new Mars()`, karena `Mars` mewarisi `Tata_surya` (membuktikan relasi *IS-A*).

### 5. Multi-Kelas dalam Satu File `.java`
Seluruh file pada pertemuan ini menuliskan beberapa kelas (`superclass` dan `subclass`) sekaligus dalam satu file `.java`. Aturan Java yang diterapkan:
* Satu file `.java` boleh memiliki banyak kelas non-`public` (*package-private*).
* Maksimal hanya boleh ada **satu** kelas `public`, dan namanya harus sama persis dengan nama file `.java`.

### 6. Penanganan *Newline Buffer* pada `Scanner`
Pada `Quiz3.java`, dipraktikkan teknik membersihkan sisa buffer input saat mencampur `nextInt()` dan `nextLine()`:
* `input.nextInt()` hanya membaca angka dan meninggalkan karakter baris baru (`\n` / Enter) di dalam buffer.
* Pemanggilan `input.nextLine();` tambahan tepat setelah `nextInt()` berfungsi membuang sisa `\n` tersebut agar pembacaan teks berikutnya (`jurusan` dan `mataKuliah`) tidak terlewat.

---

## Struktur Direktori

```text
.
└── Pert8/
    ├── SingleInheritance.java
    ├── MultilevelInheritance.java
    ├── HierarchicalInheritance.java
    ├── Bulan.java                 # Hybrid Inheritance & instanceof
    ├── Language.java              # Multiple Inheritance via Interface
    ├── Quiz1.java
    ├── Quiz2.java
    └── Quiz3.java
```

---

## Implementasi & Penjelasan Program

### A. Eksplorasi Jenis-Jenis *Inheritance*

#### 1. `SingleInheritance.java` — *Single Inheritance*
```text
One  ──▶  Two
```
* `One` memiliki method `print_pbo()`.
* `Two extends One` mewarisi `print_pbo()` dan menambahkan method `print_for()`.
* Objek `Two p` dapat memanggil method milik induknya maupun miliknya sendiri secara langsung.
* **Output**:
  ```text
  Pemrograman Beorientasi Objek
  dengan JAVA
  Pemrograman Beorientasi Objek
  ```

---

#### 2. `MultilevelInheritance.java` — *Multilevel Inheritance*
```text
Satu  ──▶  Dua  ──▶  Tiga
```
* `Dua` mewarisi `print_pbo()` dari `Satu` dan menambahkan `print_for()`.
* `Tiga` mewarisi seluruh method dari `Dua` sekaligus `Satu`, lalu menambahkan `print_lastgeek()`.
* Cukup membuat satu objek `Tiga`, ketiga method dari tiga tingkatan kelas berbeda dapat dipanggil.
* **Output**:
  ```text
  Pemrograman Berorientasi Objek
  dengan JAVA
  Pemrograman Berorientasi Objek
  ```

---

#### 3. `HierarchicalInheritance.java` — *Hierarchical Inheritance*
```text
             ┌──▶ ControlStatement
PBO ─────────┼──▶ Encapsulation
             └──▶ Inheritance
```
* `PBO` bertindak sebagai *superclass* tunggal dengan method `print_PBO()`.
* Ketiga *subclass* (`ControlStatement`, `Encapsulation`, `Inheritance`) masing-masing mewarisi `print_PBO()` dan memiliki method cetaknya sendiri.
* Di `main`, setiap objek *subclass* memanggil method warisan `print_PBO()` diikuti method spesifiknya.
* **Output**:
  ```text
  Class PBO
  Class ControlStatement 
  Class PBO
  Class Encapsulation
  Class PBO
  Class Inheritance
  ```

---

#### 4. `Bulan.java` — *Hybrid Inheritance* & Operator `instanceof`
```text
                 ┌──▶ Bumi ──▶ Bulan
Tata_surya ──────┤
                 └──▶ Mars
```
* Menggabungkan pewarisan hierarkis (`Tata_surya` ke `Bumi` dan `Mars`) dan pewarisan bertingkat (`Bumi` ke `Bulan`).
* Method `main` di kelas `Bulan` membuat objek `t` (`Tata_surya`), `b` (`Bumi`), dan `m` (`Mars`), lalu menguji relasi pewarisannya menggunakan `instanceof`:
  * `t instanceof Tata_surya` → `true` (objek dari kelas itu sendiri).
  * `b instanceof Bumi` → `true` (objek dari kelas itu sendiri).
  * `m instanceof Tata_surya` → `true` (karena `Mars` adalah turunan dari `Tata_surya`).
* **Output**:
  ```text
  true
  true
  true
  ```

---

#### 5. `Language.java` — *Multiple Inheritance* dengan `interface`
```text
Frontend (class) ───────┐
                        ├──▶ Language (extends Frontend implements Backend)
Backend (interface) ────┘
```
* `interface Backend` mendefinisikan kontrak method `connectServer()`.
* `class Frontend` menyediakan method konkret `responsive(String str)`.
* `class Language` menggabungkan keduanya (`extends Frontend implements Backend`), mengimplementasikan `connectServer()` dengan `@Override`, dan memanfaatkan method warisan `responsive()` dengan atribut `language = "Java"`.
* **Output**:
  ```text
  Java can be used as backend language.
  Java can also be used as frontend.
  ```

---

### B. Studi Kasus Interaktif (Quiz 1–3)

#### 6. `Quiz1.java` — Data Karyawan (Pewarisan Atribut)
```text
               ┌──▶ Lecturer (benefits)
Employee ──────┤
(salary)       └──▶ Staff (bonus)
```
* **Penerapan**: *Hierarchical Inheritance* berfokus pada pewarisan atribut (`salary`).
* `Lecturer` mewarisi `salary` dan menambahkan `benefits`; `Staff` mewarisi `salary` dan menambahkan `bonus`.
* Data dimasukkan pengguna melalui `Scanner` (`nextInt()`) lalu ditampilkan ringkasannya.
* **Contoh Output**:
  ```text
  === Input Data Lecturer ===
  Masukkan Salary Lecturer  : 5000000
  Masukkan Benefit Lecturer : 1000000

  === Input Data Staff ===
  Masukkan Salary Staff     : 4000000
  Masukkan Bonus Staff      : 500000

  --- HASIL DATA KARYAWAN ---
  Lecturer -> Salary: 5000000, Benefit: 1000000
  Staff    -> Salary: 4000000, Bonus: 500000
  ```

---

#### 7. `Quiz2.java` — Data Buah (Pewarisan Atribut & Method)
```text
               ┌──▶ Apple (warna, rasa, infoApple())
Fruits ────────┤
(kategori,     └──▶ Mango (warna, rasa, infoMango())
 infoUmum())
```
* **Penerapan**: *Hierarchical Inheritance* yang mewariskan atribut sekaligus method (`infoUmum()`).
* Pengguna memasukkan `kategori`, `warna`, dan `rasa` untuk objek `Apple` dan `Mango` menggunakan `nextLine()`.
* Setiap objek menampilkan kategori lewat method warisan `infoUmum()` diikuti detail masing-masing (`infoApple()` / `infoMango()`).
* **Contoh Output**:
  ```text
  --- HASIL DATA BUAH ---
  Kategori : Buah Tropis
  Apel berwarna Merah dan rasanya Manis.

  Kategori : Buah Tropis
  Mangga berwarna Kuning dan rasanya Manis Asam.
  ```

---

#### 8. `Quiz3.java` — Data Akademik (Pewarisan + Penanganan Buffer `Scanner`)
```text
               ┌──▶ Student (jurusan, infoKuliah())
Person ────────┤
(nama, umur,   └──▶ Teacher (mataKuliah, infoMengajar())
 perkenalan())
```
* **Penerapan**: *Hierarchical Inheritance* dengan kombinasi tipe data `String` dan `int` pada input interaktif.
* `Person` menyimpan atribut umum (`nama`, `umur`) dan method `perkenalan()`.
* `Student` menambahkan `jurusan` dan `infoKuliah()`; `Teacher` menambahkan `mataKuliah` dan `infoMengajar()`.
* Menggunakan `input.nextLine();` setelah `input.nextInt();` untuk membersihkan *newline buffer* agar input `jurusan` dan `mataKuliah` terbaca dengan benar.
* **Contoh Output**:
  ```text
  --- HASIL DATA STUDENT ---
  Halo, nama saya Fernand, umur 19 tahun.
  Saya mahasiswa jurusan Sistem Informasi.

  --- HASIL DATA TEACHER ---
  Halo, nama saya Budi, umur 38 tahun.
  Saya mengajar mata kuliah PBO.
  ```

---

## Ringkasan Perbandingan Program

| File / Kelas Utama | Jenis *Inheritance* | *Superclass* / `interface` | *Subclass* | Fokus Konsep Utama |
| :--- | :--- | :--- | :--- | :--- |
| `SingleInheritance.java` | *Single* | `One` | `Two` | Dasar kata kunci `extends` & pewarisan method |
| `MultilevelInheritance.java` | *Multilevel* | `Satu` → `Dua` | `Tiga` | Pewarisan berantai lintas generasi kelas |
| `HierarchicalInheritance.java` | *Hierarchical* | `PBO` | `ControlStatement`, `Encapsulation`, `Inheritance` | Satu induk diwarisi beberapa anak sekaligus |
| `Bulan.java` | *Hybrid* | `Tata_surya`, `Bumi` | `Bumi`, `Mars`, `Bulan` | Kombinasi pola pewarisan & pengujian `instanceof` |
| `Language.java` | *Multiple* (via `interface`) | `Frontend` (class), `Backend` (interface) | `Language` | `extends` + `implements`, `interface`, `@Override` |
| `Quiz1.java` | *Hierarchical* | `Employee` | `Lecturer`, `Staff` | Pewarisan atribut + input numerik (`nextInt`) |
| `Quiz2.java` | *Hierarchical* | `Fruits` | `Apple`, `Mango` | Pewarisan atribut & method + input teks (`nextLine`) |
| `Quiz3.java` | *Hierarchical* | `Person` | `Student`, `Teacher` | Pewarisan campuran tipe data + pembersihan *newline buffer* |