package Pert07;

public class Quiz1Bagian1{
    String judul;
    String penulis;
    int tahunTerbit;

    public Quiz1Bagian1(String judul, String penulis, int tahunTerbit){
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilkankanInfo(){
        System.out.println("\n===== Data Buku =====");
        System.out.println("Judul           : " + judul);
        System.out.println("penulis         : " + penulis);
        System.out.println("Tahun Terbit    : " + tahunTerbit);
    }
}