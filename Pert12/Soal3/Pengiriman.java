package Pert12.Soal3;

public class Pengiriman {
    public String namaLayanan;
    public int berat = 0;
    public int tarifPerKg = 0;

    public int getBiayaTambahan(){
        return 0;
    }

    public int hitungBiaya(int berat) throws Exception {
        if(berat < 1){
            throw new Exception("Berat tidak boleh kurang dari 1 kg");
        }if(berat > 50){
            throw new Exception("Berat tidak boleh lebih dari 50 kg");
        }
        this.berat = berat;
        return berat * tarifPerKg;
    } 
}