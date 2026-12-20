package Pert12.Soal3;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Pengiriman[] daftarLayanan = {
            new Reguler(),
            new Express(),
            new ExpressPremium()
        };

        int jumlahTransaksiBerhasil = 0;
        int totalPendapatan = 0;

        while (true) {
            try {
                System.out.println("1. Reguler  2. Express  3. Express Premium  0. Keluar");
                System.out.print("Pilih layanan : ");
                int pilihan = input.nextInt();
                input.nextLine();

                if (pilihan == 0) {
                    System.out.println("Jumlah transaksi berhasil : " + jumlahTransaksiBerhasil);
                    System.out.println("Total pendapatan : Rp" + totalPendapatan);
                    System.out.println("Terima kasih. Program selesai.");
                    break;
                }

                Pengiriman layananDipilih = daftarLayanan[pilihan - 1];

                System.out.print("Nama pelanggan : ");
                String namaPelanggan = input.nextLine();

                System.out.print("Berat barang : ");
                int berat = input.nextInt();
                input.nextLine();

                int totalBiaya = layananDipilih.hitungBiaya(berat);

                System.out.println("===== STRUK PENGIRIMAN =====");
                System.out.println("Nama pelanggan : " + namaPelanggan);
                System.out.println("Jenis layanan : " + layananDipilih.namaLayanan);
                System.out.println("Berat barang : " + berat + " kg");
                System.out.println("Tarif per kg : Rp" + layananDipilih.tarifPerKg);
                System.out.println("Biaya tambahan : Rp" + layananDipilih.getBiayaTambahan());
                System.out.println("Total biaya : Rp" + totalBiaya);
                System.out.println("Transaksi berhasil.");

                jumlahTransaksiBerhasil++;
                totalPendapatan += totalBiaya;

            } catch (InputMismatchException e) {
                System.out.println("Berat barang harus berupa bilangan bulat.");
                System.out.println("Transaksi gagal.");
                if (input.hasNextLine()) {
                    input.nextLine();
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Pilihan layanan tidak tersedia.");
                System.out.println("Transaksi gagal.");
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("Transaksi gagal.");
            } finally {
                System.out.println("Proses transaksi selesai.\n");
            }
        }

        input.close();
    }
}