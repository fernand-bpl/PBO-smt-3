package ProjectMandiri;
import java.lang.Math;
import java.util.Scanner;

// 1. Membuat class baru sebagai "kapsul" untuk membungkus data dan method
class PenyewaanBadminton {
    
    // 2. Mendeklarasikan atribut dengan access modifier 'private'
    private String namaPenyewa;
    private int pilihanLapangan;
    private int lamaSewa;
    private double hargaPerJam;
    private String namaLapangan;
    private double totalHarga;
    private double hargaAwal;

    // 3. Menyediakan method 'public' setter dan getter
    
    // Setter method untuk mengatur nama
    public void setNamaPenyewa(String namaPenyewa) {
        this.namaPenyewa = namaPenyewa;
    }

    // Getter method untuk mengambil nama
    public String getNamaPenyewa() {
        return this.namaPenyewa;
    }

    // Setter untuk pilihan lapangan yang sekaligus menentukan harga dan nama lapangan
    public void setPilihanLapangan(int pilihanLapangan) {
        this.pilihanLapangan = pilihanLapangan;
        switch(this.pilihanLapangan){
            case 1: 
                this.hargaPerJam = 40000;
                this.namaLapangan = "Reguler";
                break;
            case 2:
                this.hargaPerJam = 75000;
                this.namaLapangan = "VIP Karpet Vinyl";
                break;
            default:
                this.hargaPerJam = 40000;
                this.namaLapangan = "Reguler";
                break;
        }
    }

    // Setter untuk lama sewa
    public void setLamaSewa(int lamaSewa) {
        this.lamaSewa = lamaSewa;
    }

    // Method untuk memproses perhitungan total (Logic disembunyikan di dalam class)
    public void hitungTotalSewa() {
        this.hargaAwal = this.lamaSewa * this.hargaPerJam;
        this.totalHarga = this.hargaAwal;

        if(this.lamaSewa > 3){
            System.out.println("Selamat anda mendapatkan diskon 20%!");
            double diskon = this.totalHarga * 0.20;
            this.totalHarga -= diskon;
            
            diskon = Math.ceil(diskon);
            System.out.println("Diskon anda sebesar: " + diskon);
            
            this.totalHarga = Math.ceil(this.totalHarga);
        }
    }

    // Method untuk menampilkan struk
    public void tampilkanStruk() {
        System.out.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("    Struk Penyewaan Lapangan Badminton      ");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Nama Penyewa: " + this.namaPenyewa);
        System.out.println("Tipe Lapangan: " + this.namaLapangan);
        System.out.println("Lama Sewa: " + this.lamaSewa + " jam");

        if(this.hargaAwal == this.totalHarga){
            System.out.println("Total Bayar: " + this.totalHarga);
        }else{
            System.out.println("Harga Awal: " + this.hargaAwal);
            System.out.println("Total Bayar: " + this.totalHarga);
        }
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    }
}

// Class Main untuk menjalankan program
public class LatihanLiveCode {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // Membuat objek (instance) dari class PenyewaanBadminton[cite: 1]
        PenyewaanBadminton sewa = new PenyewaanBadminton();

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Sistem Penyewaan Lapangan Badminton");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        
        System.out.print("Masukkan Nama Penyewa: ");
        // Menggunakan setter untuk memodifikasi nilai private atribut[cite: 1]
        sewa.setNamaPenyewa(input.nextLine());

        System.out.println("\nTipe Lapangan Badminton: ");
        System.out.println("1. Reguler (Rp 40.000/jam)");
        System.out.println("2. VIP Karpet Vinyl (Rp 75.000/jam)");
        System.out.print("Masukkan Pilihan (1/2): ");
        sewa.setPilihanLapangan(input.nextInt());

        System.out.print("Lama Sewa (jam): ");
        sewa.setLamaSewa(input.nextInt());

        // Memanggil method kalkulasi dan output
        sewa.hitungTotalSewa();
        sewa.tampilkanStruk();

        input.close();
    }
}