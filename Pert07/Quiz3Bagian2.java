package Pert07;
import java.util.Scanner;

public class Quiz3Bagian2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Memanggil class Barang
        Quiz3Bagian1 brg = new Quiz3Bagian1("KB01", "Keyboard", 150000, 10);
        int pilihan = 0;

        while (pilihan != 4) {
            System.out.println("\n=== MENU TOKO ===");
            System.out.println("1. Tampilkan Barang");
            System.out.println("2. Tambah Stok");
            System.out.println("3. Beli Barang");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            
            if (input.hasNextInt()) {
                pilihan = input.nextInt();
                switch (pilihan) {
                    case 1: brg.tampilkanBarang(); break;
                    case 2:
                        System.out.print("Masukkan jumlah stok ditambahkan: ");
                        brg.tambahStok(input.nextInt());
                        break;
                    case 3:
                        System.out.print("Masukkan jumlah dibeli: ");
                        brg.jualBarang(input.nextInt());
                        break;
                    case 4: System.out.println("Program dihentikan."); break;
                    default: System.out.println("Pilihan tidak valid.");
                }
            } else {
                System.out.println("Input tidak valid!");
                input.next();
            }
        }
        input.close();
    }
}