package Pert08;
import java.util.Scanner;

class Fruits {
    String kategori;

    public void infoUmum() {
        System.out.println("Kategori : " + kategori);
    }
}

class Apple extends Fruits {
    String warna;
    String rasa;

    public void infoApple() {
        System.out.println("Apel berwarna " + warna + " dan rasanya " + rasa + ".");
    }
}

class Mango extends Fruits {
    String warna;
    String rasa;

    public void infoMango() {
        System.out.println("Mangga berwarna " + warna + " dan rasanya " + rasa + ".");
    }
}

public class Quiz2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Apple a = new Apple();
        System.out.println("=== Input Data Apel ===");
        System.out.print("Masukkan Kategori : ");
        a.kategori = input.nextLine();
        System.out.print("Masukkan Warna    : ");
        a.warna = input.nextLine();
        System.out.print("Masukkan Rasa     : ");
        a.rasa = input.nextLine();

        Mango m = new Mango();
        System.out.println("\n=== Input Data Mangga ===");
        System.out.print("Masukkan Kategori : ");
        m.kategori = input.nextLine();
        System.out.print("Masukkan Warna    : ");
        m.warna = input.nextLine();
        System.out.print("Masukkan Rasa     : ");
        m.rasa = input.nextLine();

        System.out.println("\n--- HASIL DATA BUAH ---");
        a.infoUmum();
        a.infoApple();
        System.out.println();
        m.infoUmum();
        m.infoMango();

        input.close();
    }
}