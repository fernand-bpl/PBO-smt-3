# Implementasi Polymorphism & Hierarchical Inheritance (Pertemuan 10)

Program ini mengimplementasikan konsep **Polymorphism** ("banyak bentuk") dan **Hierarchical Inheritance** dalam pemrograman berorientasi objek (OOP) berbasis Java pada *package* `Pert10`. Polymorphism memungkinkan satu nama *method* yang sama (`bergerak()`) dijalankan dengan perilaku berbeda sesuai tipe objek aslinya saat *runtime* (pengikatan dinamis)[cite: 1].

## Konsep Utama yang Diterapkan

* **Hierarchical Inheritance:** Satu *superclass* (`Hewan`) mewariskan atribut dan perilaku umum ke beberapa *subclass* (`HewanBerjalan`, `HewanBerenang`, `HewanTerbang`), sehingga kode lebih terstruktur dan mudah digunakan kembali[cite: 1].
* **Method Overriding:** Setiap *subclass* menulis ulang *method* `bergerak()` sesuai cara bergerak spesifik tiap jenis hewan, sekaligus memiliki *method* tambahan khusus (`infoLangkah()`, `menyelam()`, `menukik()`)[cite: 1].
* **Access Modifier:** Menggunakan `private` untuk menyembunyikan data inti (diakses lewat *getter*), `protected` pada `habitat` agar dapat diakses oleh *subclass* turunan, dan `public` untuk *method* utama serta *class*.
* **Referensi bertipe `Hewan`:** Di `MainHewan`, objek turunan disimpan menggunakan tipe referensi `Hewan` sehingga pemanggilan `bergerak()` akan menyesuaikan bentuk objek sebenarnya saat program berjalan[cite: 1].

## Struktur File (`Pert10`)

* `Hewan.java` — *Superclass* yang memuat atribut `nama` (`private`) dan `habitat` (`protected`) serta *method* dasar `bergerak()`.
* `HewanBerjalan.java` — *Subclass* untuk hewan darat dengan atribut `jumlahKaki`, *override* `bergerak()`, dan *method* `infoLangkah()`.
* `HewanBerenang.java` — *Subclass* untuk hewan air dengan atribut `jenisSirip`, *override* `bergerak()`, dan *method* `menyelam()`.
* `HewanTerbang.java` — *Subclass* untuk hewan udara dengan atribut `rentangSayap`, *override* `bergerak()`, dan *method* `menukik()`.
* `MainHewan.java` — *Class* utama untuk menjalankan demonstrasi objek dan *method* pada tiap *class*.