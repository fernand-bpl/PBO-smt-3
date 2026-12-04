package Pert06;

public class BLapangan {
    private String tipeLapangan;
    private double hargaPerJam;

    public BLapangan(String tipeLapangan, double hargaPerJam) {
        this.tipeLapangan = tipeLapangan;
        this.hargaPerJam = hargaPerJam;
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
}