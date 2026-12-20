package Pert12.Soal1;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("1. Kucing");
        System.out.println("2. Anjing");
        System.out.print("Masukkan Pilihan: ");

        try{
            int pilihan = input.nextInt();

            Hewan hewanPilihan;
            String namaHewan;

            if(pilihan == 1){
                hewanPilihan = new Kucing();
                namaHewan = "Kucing";
                System.out.println("Hewan yang dipilih adalah " + namaHewan);
                System.out.println("Suara " + namaHewan + " adalah");
                hewanPilihan.suara();
            }else if(pilihan == 2){
                hewanPilihan = new Anjing();
                namaHewan = "Anjing";
                System.out.println("Hewan yang dipilih adalah " + namaHewan);
                System.out.println("Suara " + namaHewan + " adalah");
                hewanPilihan.suara();
            }else{
                System.out.println("Pilihan tidak tersedia!");
            }
        }catch(InputMismatchException e){
                System.out.println("Terjadi kesalahan!");
            } finally{
                input.close();
            }
    }
}
