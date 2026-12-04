package Pert07;

public class Quiz3Bagian1 {
    private String kodeBarang;
    private String namaBarang;
    private double harga;
    private int stok;

    public Quiz3Bagian1(String kodeBarang, String namaBarang, double harga, int stok) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        
        if (harga > 0) {
            this.harga = harga;
        } else {
            this.harga = 0;
        }
        
        if (stok >= 0) {
            this.stok = stok;
        } else {
            this.stok = 0;
        }
    }

    public String getNamaBarang() { return namaBarang; }
    public int getStok() { return stok; }

    public void tampilkanBarang() {
        System.out.println("Kode Barang : " + kodeBarang);
        System.out.println("Nama Barang : " + namaBarang);
        // Mencetak langsung tipe data double
        System.out.println("Harga       : Rp" + harga);
        System.out.println("Sisa Stok   : " + stok);
    }

    public void tambahStok(int jumlah) {
        if (jumlah > 0) {
            this.stok += jumlah;
            System.out.println("Stok berhasil ditambahkan. Stok sekarang: " + this.stok);
        } else {
            System.out.println("Gagal: Jumlah penambahan harus lebih dari 0.");
        }
    }

    public double hitungTotal(int jumlah) {
        return this.harga * jumlah;
    }

    public void jualBarang(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Transaksi gagal: Jumlah pembelian harus > 0.");
        } else if (jumlah > this.stok) {
            System.out.println("Transaksi gagal: Stok tidak mencukupi.");
        } else {
            double subtotal = hitungTotal(jumlah);
            
            double diskon;
            if (subtotal >= 500000) {
                diskon = subtotal * 0.10;
            } else {
                diskon = 0;
            }
            
            double totalBayar = subtotal - diskon;
            this.stok -= jumlah; 

            System.out.println("\n=== STRUK PEMBELIAN ===");
            System.out.println("Nama Barang : " + this.namaBarang);
            // Mencetak langsung tipe data double
            System.out.println("Harga       : Rp" + this.harga);
            System.out.println("Jumlah      : " + jumlah);
            System.out.println("Subtotal    : Rp" + subtotal);
            System.out.println("Diskon 10   : Rp" + diskon); 
            System.out.println("Total Bayar : Rp" + totalBayar);
            System.out.println("Sisa Stok   : " + this.stok);
            System.out.println("Transaksi berhasil!");
        }
    }
}