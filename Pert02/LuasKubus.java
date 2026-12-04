package Pert02;

import java.lang.Math;
import java.util.Scanner;

public class LuasKubus {
    static int luaskubus (int sisi){
        return 6*(sisi * 2);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int sisi;

        System.out.print("Masukkan Sisi = ");
        sisi = input.nextInt();

        int luas = luaskubus(sisi);

        System.out.println("sisi = " + sisi);
        System.out.println("luas kubus = " + Math.ceil (luas));

        input.close();
    }
}