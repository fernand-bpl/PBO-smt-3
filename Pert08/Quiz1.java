package Pert08;
import java.util.Scanner;

class Employee {
    int salary;
}

class Lecturer extends Employee {
    int benefits;
}

class Staff extends Employee {
    int bonus;
}

public class Quiz1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Lecturer p = new Lecturer();
        System.out.println("=== Input Data Lecturer ===");
        System.out.print("Masukkan Salary Lecturer  : ");
        p.salary = input.nextInt();
        System.out.print("Masukkan Benefit Lecturer : ");
        p.benefits = input.nextInt();

        Staff s = new Staff();
        System.out.println("\n=== Input Data Staff ===");
        System.out.print("Masukkan Salary Staff     : ");
        s.salary = input.nextInt();
        System.out.print("Masukkan Bonus Staff      : ");
        s.bonus = input.nextInt();

        System.out.println("\n--- HASIL DATA KARYAWAN ---");
        System.out.println("Lecturer -> Salary: " + p.salary + ", Benefit: " + p.benefits);
        System.out.println("Staff    -> Salary: " + s.salary + ", Bonus: " + s.bonus);

        input.close();
    }
}