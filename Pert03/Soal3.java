package Pert03;

import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner ctk = new Scanner(System.in);
        int totalPembelian;
        
        System.out.print("Masukkan total pembelian : Rp ");
        totalPembelian = ctk.nextInt();
        
        if (totalPembelian >= 100000) {
            System.out.println("Selamat! Anda mendapatkan diskon.");
        } else {
            System.out.println("Maaf, Anda tidak mendapatkan diskon karena pembelian kurang dari batas minimum.");
        }
        ctk.close();
    }
}
