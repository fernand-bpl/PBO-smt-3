package Pert07;

public class Quiz2Bagian1 {
    private int Nim;
    private String Nama;
    private double NilaiTugas;
    private double NilaiUTS;
    private double NilaiUAS;

    public Quiz2Bagian1 ( int nim, String nama, double nilaiTugas, double nilaiUts, double nilaiUas) {
        this.Nim = nim;
        this.Nama = nama;
        setNilaiTugas(nilaiTugas);
        setNilaiUTS(nilaiUts);
        setnilaiUAS(nilaiUas);
    }

    public int getNim () {
        return Nim;
    }

    public String getNama() {
        return Nama;
    }

    public double getNilaiTugas() {
        return NilaiTugas;
    }

    public double getNilaiUTS() {
        return NilaiUTS;
    }

    public double getnilaiUAS() {
        return NilaiUAS;
    }

    public void setNilaiTugas(double NilaiTugas) {
        if (NilaiTugas >= 0 && NilaiTugas <= 100 ) {
            this.NilaiTugas = NilaiTugas;
        } else {
            System.out.println("NILAI TUGAS TIDAK VALID");
        }
    }

    public void setNilaiUTS(double NilaiUTS) {
        if (NilaiUTS >= 0 && NilaiUTS <=100 ) {
            this.NilaiUTS = NilaiUTS;
        } else {
            System.out.println("NILAI UTS TIDAK VALLID");
        }
    }

    public void setnilaiUAS(double NilaiUAS) {
        if (NilaiUAS >= 0 && NilaiUAS <= 100) {
            this.NilaiUAS = NilaiUAS;
        } else {
            System.out.println("NILAI UAS TIDAK VALID");
        }
    }

    public double hitungNilaiAkhir() {
        return (NilaiTugas * 0.30) + (NilaiUTS * 0.30) + (NilaiUAS * 0.40);
    }

    public String tampilkanStatus() {
        if (hitungNilaiAkhir() >= 60 ) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }





    
}