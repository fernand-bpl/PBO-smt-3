package Pert04;

import java.util.Scanner;
import java.lang.Math;

public class DuaTiga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String namaPenyewa;
        int pilihanLapangan;
        int lamaSewa;
        double hargaPerJam = 0.0;
        String namaLapangan = "";

        System.out.println("=== SISTEM PENYEWAAN LAPANGAN BADMINTON ===");
        System.out.print("Masukkan Nama Penyewa: ");
        namaPenyewa = input.nextLine();

        System.out.println("\nPilih Tipe Lapangan:");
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
            System.out.println("Pilihan tidak valid! Lapangan diatur ke Reguler secara default.");
            hargaPerJam = 40000;
            namaLapangan = "Reguler";
        }

        System.out.print("Lama Sewa (Jam): ");
        lamaSewa = input.nextInt();

        double totalHarga = lamaSewa * hargaPerJam;

        if (lamaSewa > 3) {
            System.out.println("\nSelamat! Anda mendapat diskon 20%");
            double diskon = totalHarga * 0.20;
            totalHarga = totalHarga - diskon;
        }

        totalHarga = Math.ceil(totalHarga);

        System.out.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("STRUK PENYEWAAN LAPANGAN BADMINTON");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Nama Penyewa : " + namaPenyewa);
        System.out.println("Tipe Lapangan: " + namaLapangan);
        System.out.println("Lama Sewa    : " + lamaSewa + " Jam");
        System.out.println("Total Bayar  : Rp" + totalHarga);
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        input.close();
    }
}