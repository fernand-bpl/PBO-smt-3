package Pert02;
import java.lang.Math;
import java.util.Scanner;
public class LuasPermukaanTabung {
    public static void main(String[] args) {
        double r;
        double t;

        Scanner kbd = new Scanner(System.in);

        System.out.print("Masukkan Jari-jari: ");
        r = kbd.nextDouble();
        System.out.print("Masukkan Tinggi: ");
        t = kbd.nextDouble();

        double luas;
        luas = 2 * Math.PI * r * (r + t);

        System.out.println("Jari jari: " + r);
        System.out.println("Tinggi: " + t);
        System.out.println("Volume: " + luas);
        System.out.println("Volume: " + Math.ceil(luas));

        kbd.close();
}
}   