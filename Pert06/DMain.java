package Pert06;

import java.util.Scanner;

public class DMain {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        APenyewa penyewa = new APenyewa();
        CPenyewaan transaksi = new CPenyewaan();
        BLapangan lapangan;

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Sistem Penyewaan Lapangan Badminton");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        System.out.print("Masukkan Nama Penyewa: ");
        penyewa.setNama(input.nextLine());

        System.out.println("\nTipe Lapangan Badminton: ");
        System.out.println("1. Reguler (Rp 40.000/jam)");
        System.out.println("2. VIP Karpet Vinyl (Rp 75.000/jam)");
        System.out.print("Masukkan Pilihan (1/2): ");
        int pilihanLapangan = input.nextInt();

        if (pilihanLapangan == 2) {
            lapangan = new BLapangan("VIP Karpet Vinyl", 75000);
        } else {
            lapangan = new BLapangan("Reguler", 40000);
        }

        System.out.print("Lama Sewa (jam): ");
        transaksi.setLamaSewa(input.nextInt());

        transaksi.hitungBiaya(lapangan.getHargaPerJam());

        System.out.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Struk Penyewaan Lapangan Badminton");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Nama Penyewa: " + penyewa.getNama());
        System.out.println("Tipe Lapangan: " + lapangan.getTipeLapangan());
        System.out.println("Lama Sewa: " + transaksi.getLamaSewa() + " jam");

        if (transaksi.getDiskon() > 0) {
            System.out.println("Selamat anda mendapatkan diskon 20%!");
            System.out.println("Diskon anda sebesar: " + transaksi.getDiskon());
            System.out.println("Harga Awal: " + transaksi.getHargaAwal());
        }

        System.out.println("Total Bayar: " + transaksi.getTotalHarga());
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        input.close();
    }
}