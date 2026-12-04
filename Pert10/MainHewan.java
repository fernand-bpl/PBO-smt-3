package Pert10;

public class MainHewan {
    public static void main(String[] args) {
        Hewan induk = new Hewan("Satwa", "alam bebas");
        Hewan berjalan = new HewanBerjalan("Kucing", "darat", 4);
        Hewan berenang = new HewanBerenang("Lumut / Ikan Koi", "air tawar", "sirip dada dan ekor");
        Hewan terbang = new HewanTerbang("Elang", "udara", 175.5);

        induk.bergerak();
        berjalan.bergerak();
        berenang.bergerak();
        terbang.bergerak();

        System.out.println("\nMethod Khusus Tiap Subclass: ");
        HewanBerjalan hb = (HewanBerjalan) berjalan;
        hb.infoLangkah();

        HewanBerenang hbr = (HewanBerenang) berenang;
        hbr.menyelam(5);

        HewanTerbang ht = (HewanTerbang) terbang;
        ht.menukik(120);
    }
}