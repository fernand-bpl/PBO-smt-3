package Pert10;

public class Hewan {
    private String nama;
    protected String habitat;

    public Hewan(String nama, String habitat) {
        this.nama = nama;
        this.habitat = habitat;
    }

    public String getNama() {
        return nama;
    }

    protected void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public void bergerak() {
        System.out.println(nama + " berada di habitat " + habitat + " dan sedang bergerak.");
    }
}