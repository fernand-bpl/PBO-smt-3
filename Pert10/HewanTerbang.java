package Pert10;

public class HewanTerbang extends Hewan {
    private double rentangSayap;

    public HewanTerbang(String nama, String habitat, double rentangSayap) {
        super(nama, habitat);
        this.rentangSayap = rentangSayap;
    }

    public double getRentangSayap() {
        return rentangSayap;
    }

    @Override
    public void bergerak() {
        System.out.println(getNama() + " terbang di " + habitat + " dengan rentang sayap " + rentangSayap + " cm.");
    }

    public void menukik(int ketinggianMeter) {
        System.out.println(getNama() + " menukik dari ketinggian " + ketinggianMeter + " meter.");
    }
}