package Pert11;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan bulat a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan bulat b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian a / b = " + hasil);
                break; 
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid! Harus berupa bilangan bulat.");
                sc.nextLine(); 
            } catch (ArithmeticException e) {
                System.out.println("Pembagian tidak valid! Nilai b tidak boleh 0.");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---\n");
            }
        }

        sc.close();
    }
}