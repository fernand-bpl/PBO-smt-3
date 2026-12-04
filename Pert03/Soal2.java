package Pert03;

import java.util.Scanner;

public class Soal2 {
    public static void main(String[] args) {
        Scanner ctk = new Scanner(System.in);
        int bilangan;
        
        System.out.print("Masukkan bilangan : ");
        bilangan = ctk.nextInt();
        
        if (bilangan % 2 == 0) {
            System.out.println(bilangan + " adalah bilangan GENAP");
        } else {
            System.out.println(bilangan + " adalah bilangan GANJIL");
        }
        ctk.close();
    }
}
