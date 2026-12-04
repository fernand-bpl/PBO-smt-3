package Pert03;

import java.util.Scanner;

public class Soal4 {
    public static void main(String[] args) {
        Scanner ctk = new Scanner(System.in);
        int kode;
        
        System.out.print("Masukkan kode hari (0-6) : ");
        kode = ctk.nextInt();
        
        if (kode == 0) {
            System.out.println("Hari Minggu");
        } else if (kode == 1) {
            System.out.println("Hari Senin");
        } else if (kode == 2) {
            System.out.println("Hari Selasa");
        } else if (kode == 3) {
            System.out.println("Hari Rabu");
        } else if (kode == 4) {
            System.out.println("Hari Kamis");
        } else if (kode == 5) {
            System.out.println("Hari Jumat");
        } else if (kode == 6) {
            System.out.println("Hari Sabtu");
        } else {
            System.out.println("Kode yang dimasukkan tidak valid");
        }
        ctk.close();
    }
}
