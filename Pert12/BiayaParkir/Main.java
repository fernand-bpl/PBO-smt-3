package Pert12.Soal2;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("1. Motor");
                System.out.println("2. Mobil");
                System.out.println("3. Bus");
                System.out.print("Pilih jenis kendaraan : ");
                int pilihan = input.nextInt();

                Kendaraan kendaraan;

                if (pilihan == 1) {
                    kendaraan = new Motor();
                } else if (pilihan == 2) {
                    kendaraan = new Mobil();
                } else if (pilihan == 3) {
                    kendaraan = new Bus();
                } else {
                    throw new IllegalArgumentException("Pilihan jenis kendaraan tidak tersedia.");
                }

                System.out.print("Masukkan lama parkir : ");
                int jam = input.nextInt();

                if (jam <= 0) {
                    throw new IllegalArgumentException("Lama parkir harus lebih dari 0.");
                }

                int totalBiaya = kendaraan.hitungBiaya(jam);

                System.out.println("===== STRUK PARKIR =====");
                System.out.println("Jenis kendaraan : " + kendaraan.jenisKendaraan);
                System.out.println("Tarif per jam : Rp" + kendaraan.tarifPerJam);
                System.out.println("Lama parkir : " + jam + " jam");
                System.out.println("Total biaya : Rp" + totalBiaya);

                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka.");
                System.out.println("Silakan masukkan kembali data.");
                input.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                System.out.println("Silakan masukkan kembali data.");
            } finally {
                System.out.println("Proses pengecekan parkir selesai.\n");
            }
        }

        input.close();
    }
}