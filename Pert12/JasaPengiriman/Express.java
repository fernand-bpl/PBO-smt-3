package Pert12.Soal3;

public class Express extends Pengiriman {
    public int biayaTambahan = 5000;

    {
        namaLayanan = "Express";
        tarifPerKg = 20000;
    }

    @Override
    public int getBiayaTambahan() {
        return biayaTambahan;
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        return super.hitungBiaya(berat) + getBiayaTambahan();
    }
}