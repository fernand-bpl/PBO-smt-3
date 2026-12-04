package Pert07;
import java.util.Scanner;

public class Quiz2Bagian2 {
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);

        System.out.println("MASUKAN DATA MAHASISWA");
        System.out.print("Masukan Nama Mahasiswa\t: ");
        String Nama = input.nextLine();

        System.out.print("Masukan NIM Mahasasiswa\t: ");
        int NIM = input.nextInt();

        System.out.print("Masukan Nilai Tugas Mahasiswa\t: " );
        double NilaiTugas = input.nextDouble();

        System.out.print("Masukan Nilai UTS\t: ");
        double NilaiUTS = input.nextDouble();

        System.out.print("Masukan Nilai UAS\t: ");
        double NilaiUAS = input.nextDouble();

        Quiz2Bagian1 mhs = new Quiz2Bagian1(NIM, Nama, NilaiTugas, NilaiUTS, NilaiUAS);

        System.out.println("-- HASIL PENILAIAN MAHASISWA --");
        System.out.println("NIM\t\t\t: " + mhs.getNim());
        System.out.println("Nama\t\t\t: " + mhs.getNama());
        System.out.println("Nilai Tugas\t\t: " + mhs.getNilaiTugas());
        System.out.println("Nilai UTS\t\t: " + mhs.getNilaiUTS());
        System.out.println("Nilia UAS\t\t: " + mhs.getnilaiUAS());
        System.out.println("\nNilai AKhir\t\t: " + mhs.hitungNilaiAkhir());
        System.out.println("Status\t\t\t: " + mhs.tampilkanStatus());

        input.close();
    }
    
}