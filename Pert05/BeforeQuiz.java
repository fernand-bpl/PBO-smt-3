package Pert05;

import java.lang.Math;
import java.util.Scanner;

public class BeforeQuiz {
    public static double hitungTotalSewa(int lamaSewa, double hargaPerJam) {
        return lamaSewa * hargaPerJam;
    }

    public static void tampilkanStruk(String nama, String tipe, int lama, double total) {
        System.out.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Struk Penyewaan Lapangan Badminton");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Nama Penyewa: " + nama);
        System.out.println("Tipe Lapangan: " + tipe);
        System.out.println("Lama Sewa: " + lama + " Jam");
        System.out.println("Total Bayar: Rp " + total);
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String namaPenyewa;
        int pilihanLapangan;
        int lamaSewa;
        double hargaPerJam = 0.0;
        String namaLapangan = "";

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Sistem Penyewaan Lapangan Badminton");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.print("Masukkan Nama Penyewa: ");
        namaPenyewa = input.nextLine();

        System.out.println("\nTipe Lapangan: ");
        System.out.println("1. Reguler (Rp 40.000/jam)");
        System.out.println("2. VIP Karpet Vinyl (Rp 75.000/jam)");
        System.out.print("Masukkan Pilihan (1/2): ");
        pilihanLapangan = input.nextInt();

        if (pilihanLapangan == 1) {
            hargaPerJam = 40000;
            namaLapangan = "Reguler";
        } else if (pilihanLapangan == 2) {
            hargaPerJam = 75000;
            namaLapangan = "VIP Karpet Vinyl";
        } else {
            System.out.println("Pilihan tidak valid! Lapangan akan dialihkan ke Reguler secara Default!");
            hargaPerJam = 40000;
            namaLapangan = "Reguler";
        }

        System.out.print("Lama Sewa: ");
        lamaSewa = input.nextInt();

        double totalHarga = hitungTotalSewa(lamaSewa, hargaPerJam);

        if (lamaSewa > 3) {
            System.out.println("Selamat anda mendapatkan diskon 20");
            double diskon = totalHarga * 0.20;
            totalHarga = totalHarga - diskon;
        }

        totalHarga = Math.ceil(totalHarga);

        tampilkanStruk(namaPenyewa, namaLapangan, lamaSewa, totalHarga);

        input.close();
    }
}