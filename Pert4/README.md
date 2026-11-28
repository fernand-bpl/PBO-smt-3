# Implementasi Pertemuan 4: Function dan Parameter
**Proyek:** Sistem Penyewaan Lapangan Olahraga Badminton (`package ProjectFiks`)

Pada tahap ini, program tidak lagi ditulis secara prosedural di dalam satu blok `main`, melainkan dipecah ke dalam beberapa blok sub-program (*method*/*function*) yang memiliki tugas spesifik serta saling bertukar data melalui parameter.

---

### 1. Method *Returning Value* (Fungsi yang Mengembalikan Nilai)
*Method* jenis ini dideklarasikan dengan tipe data tertentu (bukan `void`) dan wajib memiliki pernyataan `return` untuk mengirimkan hasil akhir kembali ke pemanggilnya. Pada program ini, *returning method* digunakan untuk mengambil data dari masing-masing objek:
* **Tipe Kembalian `String`:**
  * `APenyewa.getNama()` — mengembalikan nama penyewa yang telah diinput.
  * `BLapangan.getTipeLapangan()` — mengembalikan nama kategori lapangan (Reguler, VIP, atau VVIP).
  * `BLapangan.getFasilitas()` — mengembalikan deskripsi fasilitas yang didapat pada lapangan terpilih.
* **Tipe Kembalian `int`:**
  * `CPenyewaan.getLamaSewa()` — mengembalikan durasi penyewaan lapangan dalam satuan jam.
* **Tipe Kembalian `double`:**
  * `BLapangan.getHargaPerJam()` — mengembalikan tarif sewa per jam dari lapangan yang dipilih.
  * `CPenyewaan.getHargaAwal()` — mengembalikan total biaya sebelum dikurangi potongan promo.
  * `CPenyewaan.getDiskon()` — mengembalikan nominal potongan diskon 20% yang didapat penyewa.
  * `CPenyewaan.getTotalHarga()` — mengembalikan total tagihan akhir yang harus dibayar.

---

### 2. Method *Void / Non-Returning Value* (Fungsi Tanpa Nilai Kembalian)
*Method* dengan kata kunci `void` digunakan untuk menjalankan instruksi atau mengubah kondisi internal objek tanpa mengembalikan nilai apa pun ke baris pemanggilnya:
* `APenyewa.setNama(String nama)` — menyimpan data teks nama ke dalam objek `penyewa`.
* `BLapangan.setTipeLapangan(...)`, `setHargaPerJam(...)`, dan `setFasilitas(...)` — memperbarui data detail lapangan.
* `CPenyewaan.setLamaSewa(int lamaSewa)` — memvalidasi dan menyimpan durasi waktu penyewaan.
* `CPenyewaan.hitungBiaya(double hargaPerJam)` — mengeksekusi proses perhitungan biaya awal, pengecekan syarat diskon, hingga pembulatan total biaya akhir.

---

### 3. Penerapan Parameter & *Message Passing* Antar-Objek
Program menerapkan mekanisme **Pass-by-Value** pada tipe data primitif dan referensi objek untuk menghubungkan alur kerja antar-kelas di dalam `DMain`:
* **Parameter Formal & Aktual:** Pada deklarasi `public void hitungBiaya(double hargaPerJam)`, variabel `hargaPerJam` bertindak sebagai *parameter formal* yang menerima salinan nilai dari *parameter aktual* saat dipanggil di `DMain`.
* **Komunikasi Antar-Objek (*Message Passing*):** Terlihat pada baris `transaksi.hitungBiaya(lapangan.getHargaPerJam());` di kelas `DMain`. Nilai kembalian dari *method* milik objek `lapangan` dikirimkan langsung sebagai argumen ke dalam *method* milik objek `transaksi` untuk dihitung.