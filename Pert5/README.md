# Laporan Praktikum 5 — Pemrograman Berorientasi Objek

Catatan perubahan kode program **Sistem Penyewaan Lapangan Badminton** (implementasi materi Pertemuan 2, 3, dan 4) dari versi awal (`LatihanLiveCode.java`) ke versi setelah *challenge* / perubahan dari dosen (`Pertemuan5.java`).

## Ringkasan Perubahan (*Challenge* / Koreksi)
Pada praktikum ini, program yang sudah ada sebelumnya diperbarui mengikuti *challenge* perubahan aturan dan tampilan keluaran dari dosen:

* **Penggantian percabangan `if-else` ke `switch-case`**: Pemilihan tipe lapangan (`1` untuk Reguler Rp 40.000/jam, `2` untuk VIP Karpet Vinyl Rp 75.000/jam, serta `default` ke Reguler) diubah menggunakan struktur `switch-case` agar pemilihan opsi lebih terstruktur.
* **Menampilkan nominal diskon (`cekHargaDiskon`)**: Saat durasi sewa lebih dari 3 jam (diskon 20%), program menghitung besar diskon dan menampilkannya ke layar setelah dibulatkan ke atas menggunakan `Math.ceil(diskon)`.
* **Penyimpanan harga awal dan pembaruan method `tampilkanStruk`**: Nilai sebelum diskon disimpan ke variabel `hargaAwal`, lalu parameter `tampilkanStruk` disesuaikan agar struk dapat menampilkan **Total Bayar Sebelum Promo** sekaligus **Setelah Diskon**.


