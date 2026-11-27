package NyobaTipisTipis;
import java.util.Scanner;

public class DMain {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        APenyewa penyewa = new APenyewa();
        CPenyewaan transaksi = new CPenyewaan();

        BLapangan lapangan;

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Sistem Penyewaan Lapangan Badminton");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.print("Masukkan Nama Penyewa: ");
        penyewa.setNama(input.nextLine());

        System.out.println("\nTipe Lapangan Badminton: ");
        System.out.println("1. Reguler (Rp 40.000/jam)");
        System.out.println("2. VIP Karpet Vinyl (Rp 75.000/jam)");
        System.out.println("3. VVIP Karpet Vinyl (Rp 90.000/jam)");
        System.out.print("Masukkan Pilihan (1/2/3): ");
        int pilihanLapangan = input.nextInt();

        if (pilihanLapangan == 3) {
            lapangan = new LapanganBagusBanget();
        }else if(pilihanLapangan == 2){
            lapangan = new LapanganBagus();
        }else {
            lapangan = new LapanganBiasa();
        }

        System.out.print("Lama Sewa (jam): ");
        transaksi.setLamaSewa(input.nextInt());

        transaksi.hitungBiaya(lapangan.getHargaPerJam());

        System.out.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("    Struk Penyewaan Lapangan Badminton      ");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Nama Penyewa\t\t: " + penyewa.getNama());
        System.out.println("Tipe Lapangan\t\t: " + lapangan.getTipeLapangan());
        System.out.println("Fasilitas\t\t: " + lapangan.getFasilitas());
        System.out.println("Lama Sewa\t\t: " + transaksi.getLamaSewa() + " jam");

        if (transaksi.getDiskon() > 0) {
            System.out.println("SELAMAT ANDA MENDAPATKAN DISKON 20%!");
            System.out.println("Diskon anda sebesar\t: " + transaksi.getDiskon());
            System.out.println("Harga Awal\t\t: " + transaksi.getHargaAwal());
        }

        System.out.println("Total Bayar\t\t: " + transaksi.getTotalHarga());
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        input.close();
    }
}