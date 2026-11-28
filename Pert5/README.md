# Implementasi Pertemuan 5: Encapsulation (Concept)
**Proyek:** Sistem Penyewaan Lapangan Olahraga Badminton (`package ProjectFiks`)

Pada tahap ini, program menerapkan prinsip dasar **Encapsulation** (pembungkusan data), yaitu menyatukan atribut (data) dan *method* (perilaku) di dalam satu unit kelas sekaligus membatasi akses langsung terhadap atribut tersebut dari luar kelas (*data hiding*).

---

### 1. Pembatasan Akses dengan Modifier `private` (*Data Hiding*)
Seluruh variabel instan di dalam kelas entitas dideklarasikan menggunakan hak akses `private` agar tidak dapat dibaca atau dimodifikasi secara sembarangan oleh kelas `DMain`:
* **Kelas `APenyewa`:** `private String nama;`
* **Kelas `BLapangan`:** `private String tipeLapangan;`, `private double hargaPerJam;`, dan `private String fasilitas;`
* **Kelas `CPenyewaan`:** `private int lamaSewa;`, `private double hargaAwal;`, `private double totalHarga;`, dan `private double diskon;`

Dengan penerapan ini, kode eksternal seperti `transaksi.totalHarga = 0;` tidak dapat dilakukan karena akan ditolak oleh *compiler* Java.

---

### 2. Pengendalian Akses Melalui *Getter* dan *Setter* (`public`)
Untuk berinteraksi dengan atribut yang dikunci (`private`), setiap kelas menyediakan gerbang akses resmi berupa *method* dengan hak akses `public`:
* **Mutator (*Setter*):** Berfungsi mengubah nilai atribut secara terkontrol (contoh: `setNama()`, `setTipeLapangan()`, `setHargaPerJam()`, `setFasilitas()`, dan `setLamaSewa()`).
* **Accessor (*Getter*):** Berfungsi mengambil nilai atribut untuk ditampilkan atau diproses (contoh: `getNama()`, `getTipeLapangan()`, `getHargaPerJam()`, `getFasilitas()`, `getLamaSewa()`, `getHargaAwal()`, `getDiskon()`, dan `getTotalHarga()`).
* **Atribut *Read-Only*:** Pada kelas `CPenyewaan`, atribut `hargaAwal`, `diskon`, dan `totalHarga` sengaja **tidak diberikan *setter*** (hanya memiliki *getter*). Hal ini menjamin nilai finansial transaksi hanya bisa dihitung dan diubah oleh proses internal kelas itu sendiri melalui `hitungBiaya()`.

---

### 3. Penggunaan Keyword `this`
Kata kunci `this` digunakan di dalam *setter* dan *constructor* (seperti `this.nama = nama;` pada `APenyewa` dan `this.lamaSewa = lamaSewa;` pada `CPenyewaan`) untuk merujuk secara eksplisit pada atribut milik kelas itu sendiri, sehingga tidak terjadi ambiguitas dengan variabel parameter lokal yang memiliki nama sama.