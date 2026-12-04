package Pert10;

public class HewanBerenang extends Hewan {
    private String jenisSirip;

    public HewanBerenang(String nama, String habitat, String jenisSirip) {
        super(nama, habitat);
        this.jenisSirip = jenisSirip;
    }

    public String getJenisSirip() {
        return jenisSirip;
    }

    @Override
    public void bergerak() {
        System.out.println(getNama() + " berenang di " + habitat + " menggunakan " + jenisSirip + ".");
    }

    public void menyelam(int kedalamanMeter) {
        System.out.println(getNama() + " menyelam hingga kedalaman " + kedalamanMeter + " meter.");
    }
}