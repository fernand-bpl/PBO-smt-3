package Pert12.Soal2;

public class Bus extends Kendaraan{
    {
        jenisKendaraan = "Bus";
        tarifPerJam = 10000;
    }
    
    @Override
    public int hitungBiaya(int jam){
        return tarifPerJam * jam;
    }
}
