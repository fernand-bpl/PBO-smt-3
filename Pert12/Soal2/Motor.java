package Pert12.Soal2;

public class Motor extends Kendaraan{
    {
        jenisKendaraan = "Motor";
        tarifPerJam = 2000;
    }
    
    @Override
    public int hitungBiaya(int jam){
        return tarifPerJam * jam;
    }
}
