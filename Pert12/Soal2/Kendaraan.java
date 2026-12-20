package Pert12.Soal2;

public class Kendaraan {
    public String jenisKendaraan = "Kendaraan";
    public int tarifPerJam = 0;

    public int hitungBiaya(int jam){
        return tarifPerJam * jam;
    }
}