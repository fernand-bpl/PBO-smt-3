package Pert12.Soal3;

public class Reguler extends Pengiriman {
    {
        namaLayanan = "Reguler";
        tarifPerKg = 10000;
    }

    @Override
    public int getBiayaTambahan() {
        return 0;
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        return super.hitungBiaya(berat) + getBiayaTambahan();
    }
}