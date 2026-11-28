package ProjectIndividu;
import java.lang.Math;

public class CPenyewaan {
    private int lamaSewa;
    private double hargaAwal;
    private double totalHarga;
    private double diskon;

    public void setLamaSewa(int lamaSewa) {
        if (lamaSewa > 0) {
            this.lamaSewa = lamaSewa;
        } else {
            this.lamaSewa = 0;
        }
    }

    public int getLamaSewa() {
        return this.lamaSewa;
    }

    public void hitungBiaya(double hargaPerJam) {
        this.hargaAwal = this.lamaSewa * hargaPerJam;
        this.totalHarga = this.hargaAwal;

        if (this.lamaSewa > 3) {
            this.diskon = Math.ceil(this.totalHarga * 0.20);
            this.totalHarga = Math.ceil(this.totalHarga - this.diskon);
        } else {
            this.diskon = 0;
        }
    }

    public double getHargaAwal() {
        return this.hargaAwal;
    }

    public double getTotalHarga() {
        return this.totalHarga;
    }

    public double getDiskon() {
        return this.diskon;
    }
}