package Pert03;

import java.util.Scanner;

public class Soal1 {
    public static void main(String[] args) {
        Scanner ctk = new Scanner(System.in);
        int a, b;
        
        System.out.print("Masukkan bilangan pertama : ");
        a = ctk.nextInt();
        System.out.print("Masukkan bilangan kedua : ");
        b = ctk.nextInt();
        
        if (a > b) {
            System.out.println("Bilangan terbesar adalah " + a);
        } else {
            System.out.println("Bilangan terbesar adalah " + b);
        }
        ctk.close();
    }
}
