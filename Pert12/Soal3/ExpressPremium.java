package Pert12.Soal3;

public class ExpressPremium extends Express {
    public int biayaExtraPremium = 10000;

    {
        namaLayanan = "Express Premium";
        tarifPerKg = 20000;
    }

    @Override
    public int getBiayaTambahan() {
        return super.getBiayaTambahan() + biayaExtraPremium;
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        return super.hitungBiaya(berat) + biayaExtraPremium;
    }
}