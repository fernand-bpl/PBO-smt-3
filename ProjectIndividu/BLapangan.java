package ProjectIndividu;

public class BLapangan {
    private String tipeLapangan;
    private double hargaPerJam;
    private String fasilitas;

    public BLapangan(String tipeLapangan, double hargaPerJam, String fasilitas) {
        this.tipeLapangan = tipeLapangan;
        this.hargaPerJam = hargaPerJam;
        this.fasilitas = fasilitas;
    }

    public void setTipeLapangan(String tipeLapangan) {
        this.tipeLapangan = tipeLapangan;
    }

    public String getTipeLapangan() {
        return this.tipeLapangan;
    }

    public void setHargaPerJam(double hargaPerJam) {
        this.hargaPerJam = hargaPerJam;
    }

    public double getHargaPerJam() {
        return this.hargaPerJam;
    }

    public void setFasilitas(String fasilitas) {
        this.fasilitas = fasilitas;
    }

    public String getFasilitas() {
        return this.fasilitas;
    }
}

class LapanganBiasa extends BLapangan {
    public LapanganBiasa() {
        super("Reguler", 40000, "Lantai Standar & Kipas Angin");
    }
}

class LapanganBagus extends BLapangan {
    public LapanganBagus() {
        super("VIP Karpet Vinyl", 75000, "Karpet Vinyl, AC & Ruang Tunggu");
    }
}

class LapanganBagusBanget extends BLapangan {
    public LapanganBagusBanget() {
        super("VVIP Karpet Vinyl", 90000, "Karpet Vinyl, AC & Ruang Tunggu, Sauna");
    }
}