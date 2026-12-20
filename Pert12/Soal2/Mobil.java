package Pert12.Soal2;

public class Mobil extends Kendaraan{
    {
        jenisKendaraan = "Mobil";
        tarifPerJam = 5000;
    }
        
    @Override
    public int hitungBiaya(int jam){
        return tarifPerJam * jam;
    }
}
