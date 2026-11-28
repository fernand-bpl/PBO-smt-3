# Implementasi Pertemuan 6: Encapsulation (Implementation in Case Study)
**Proyek:** Sistem Penyewaan Lapangan Olahraga Badminton (`package ProjectFiks`)

Pada tahap ini, konsep enkapsulasi diimplementasikan secara menyeluruh ke dalam studi kasus nyata penyewaan lapangan badminton dengan memisahkan tanggung jawab antar-kelas (*separation of concerns*) dan mengamankan logika bisnis di dalamnya.

---

### 1. Pemisahan Struktur Kelas Berdasarkan Entitas Sistem
Sistem dipecah menjadi 4 file kelas di dalam `package ProjectFiks` agar setiap kelas fokus mengelola datanya sendiri:
* **`APenyewa.java`:** Bertanggung jawab khusus menyimpan dan mengelola identitas pelanggan.
* **`BLapangan.java`:** Bertanggung jawab menyimpan spesifikasi master data lapangan (nama tipe, tarif per jam, dan daftar fasilitas).
* **`CPenyewaan.java`:** Bertanggung jawab memproses seluruh logika transaksi penyewaan, durasi, potongan promo, dan kalkulasi tagihan.
* **`DMain.java`:** Bertindak sebagai *driver class* yang hanya menangani alur interaksi input/output pengguna (`Scanner` dan pencetakan struk) tanpa mencampuri rumus perhitungan di dalamnya.

---

### 2. Validasi Integritas Data di Dalam *Setter*
Enkapsulasi dimanfaatkan untuk menyaring input yang tidak masuk akal sebelum disimpan ke memori objek. Pada kelas `CPenyewaan`, *method* `setLamaSewa(int lamaSewa)` dilengkapi struktur kontrol percabangan:
```java
if (lamaSewa > 0) {
    this.lamaSewa = lamaSewa;
} else {
    this.lamaSewa = 0;
}