package Pert10;

import java.util.Scanner;

public class MainHewan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama hewan berjalan: ");
        String namaJalan = input.nextLine();
        System.out.print("Masukkan habitat: ");
        String habitatJalan = input.nextLine();
        System.out.print("Masukkan jumlah kaki: ");
        int jumlahKaki = input.nextInt();
        input.nextLine(); 

        System.out.print("Masukkan nama hewan berenang: ");
        String namaRenang = input.nextLine();
        System.out.print("Masukkan habitat: ");
        String habitatRenang = input.nextLine();
        System.out.print("Masukkan jenis sirip: ");
        String jenisSirip = input.nextLine();
        System.out.print("Masukkan kedalaman menyelam (meter): ");
        int kedalaman = input.nextInt();
        input.nextLine();

        System.out.print("Masukkan nama hewan terbang: ");
        String namaTerbang = input.nextLine();
        System.out.print("Masukkan habitat: ");
        String habitatTerbang = input.nextLine();
        System.out.print("Masukkan rentang sayap (cm): ");
        double rentangSayap = input.nextDouble();
        System.out.print("Masukkan ketinggian menukik (meter): ");
        int ketinggian = input.nextInt();

        Hewan berjalan = new HewanBerjalan(namaJalan, habitatJalan, jumlahKaki);
        Hewan berenang = new HewanBerenang(namaRenang, habitatRenang, jenisSirip);
        Hewan terbang = new HewanTerbang(namaTerbang, habitatTerbang, rentangSayap);

        System.out.println("\nHasil Pergerakan Hewan");
        berjalan.bergerak();
        berenang.bergerak();
        terbang.bergerak();

        System.out.println("\nMethod Khusus Tiap Subclass");
        ((HewanBerjalan) berjalan).infoLangkah();
        ((HewanBerenang) berenang).menyelam(kedalaman);
        ((HewanTerbang) terbang).menukik(ketinggian);

        input.close();
    }
}