# Implementasi Pertemuan 9: Inheritance Detail (Hierarchical Inheritance)
**Proyek:** Sistem Penyewaan Lapangan Olahraga Badminton (`package ProjectFiks`)

Pada tahap ini, program menerapkan konsep **Inheritance** (pewarisan), yaitu mekanisme pembuatan kelas baru (*subclass*) berdasarkan kelas yang sudah ada (*superclass*) untuk mewarisi atribut dan *method*-nya sehingga menghindari penulisan kode berulang (*code reusability*).

---

### 1. Penerapan *Hierarchical Inheritance* (`extends`)
Jenis pewarisan yang diterapkan pada program ini adalah **Hierarchical Inheritance**, yaitu satu kelas induk (*superclass*) diturunkan ke beberapa kelas anak (*subclass*) sekaligus di dalam file `BLapangan.java`:
* **Superclass (Kelas Induk):**
  * `BLapangan` — menyimpan struktur dasar data dan perilaku umum yang dimiliki setiap lapangan badminton.
* **Subclass (Kelas Anak / Turunan):**
  * `LapanganBiasa extends BLapangan` — merepresentasikan lapangan kategori Reguler.
  * `LapanganBagus extends BLapangan` — merepresentasikan lapangan kategori VIP Karpet Vinyl.
  * `LapanganBagusBanget extends BLapangan` — merepresentasikan lapangan kategori VVIP Karpet Vinyl.

---

### 2. Kegunaan Ulang Kode (*Code Reusability*) & Inisialisasi `super(...)`
Dengan mewarisi `BLapangan`, ketiga kelas anak otomatis memiliki seluruh fitur kelas induk tanpa perlu mendeklarasikannya ulang:
* **Atribut Warisan:** `tipeLapangan`, `hargaPerJam`, dan `fasilitas`.
* **Method Warisan:** `getTipeLapangan()`, `setTipeLapangan()`, `getHargaPerJam()`, `setHargaPerJam()`, `getFasilitas()`, dan `setFasilitas()`.
* **Pengisian Data via `super(...)`:** Karena atribut di kelas induk `BLapangan` dikunci dengan hak akses `private`, setiap *constructor* pada kelas anak memanggil *constructor* kelas induk menggunakan kata kunci `super(...)` untuk mengirimkan detail spesifik masing-masing:
  * `LapanganBiasa` mengirimkan `("Reguler", 40000, "Lantai Standar & Kipas Angin")`
  * `LapanganBagus` mengirimkan `("VIP Karpet Vinyl", 75000, "Karpet Vinyl, AC & Ruang Tunggu")`
  * `LapanganBagusBanget` mengirimkan `("VVIP Karpet Vinyl", 90000, "Karpet Vinyl, AC & Ruang Tunggu, Sauna")`

---

### 3. Instansiasi Objek *Subclass* pada `DMain.java`
Pada kelas utama `DMain`, percabangan pilihan menu lapangan (`1`, `2`, atau `3`) kini langsung membuat objek dari masing-masing kelas turunan (`new LapanganBiasa()`, `new LapanganBagus()`, atau `new LapanganBagusBanget()`) dan tetap dapat memanggil *method* milik induknya (`getTipeLapangan()`, `getFasilitas()`, dan `getHargaPerJam()`) untuk perhitungan biaya serta pencetakan struk.