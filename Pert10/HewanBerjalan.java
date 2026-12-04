package Pert10;

public class HewanBerjalan extends Hewan {
    private int jumlahKaki;

    public HewanBerjalan(String nama, String habitat, int jumlahKaki) {
        super(nama, habitat);
        this.jumlahKaki = jumlahKaki;
    }

    public int getJumlahKaki() {
        return jumlahKaki;
    }

    @Override
    public void bergerak() {
        System.out.println(getNama() + " berjalan di " + habitat + " dengan " + jumlahKaki + " kaki.");
    }

    public void infoLangkah() {
        System.out.println("Langkah " + getNama() + " terdeteksi pada tipe hewan berjalan (" + jumlahKaki + " kaki).");
    }
}