package Pert08;
import java.util.Scanner;

class Person {
    String nama;
    int umur;

    public void perkenalan() {
        System.out.println("Halo, nama saya " + nama + ", umur " + umur + " tahun.");
    }
}

class Student extends Person {
    String jurusan;

    public void infoKuliah() {
        System.out.println("Saya mahasiswa jurusan " + jurusan + ".");
    }
}

class Teacher extends Person {
    String mataKuliah;

    public void infoMengajar() {
        System.out.println("Saya mengajar mata kuliah " + mataKuliah + ".");
    }
}

public class Quiz3{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Student mhs = new Student();
        System.out.println("=== Input Data Student ===");
        System.out.print("Masukkan Nama    : ");
        mhs.nama = input.nextLine();
        System.out.print("Masukkan Umur    : ");
        mhs.umur = input.nextInt();
        input.nextLine(); 
        System.out.print("Masukkan Jurusan : ");
        mhs.jurusan = input.nextLine();

        Teacher dosen = new Teacher();
        System.out.println("\n=== Input Data Teacher ===");
        System.out.print("Masukkan Nama        : ");
        dosen.nama = input.nextLine();
        System.out.print("Masukkan Umur        : ");
        dosen.umur = input.nextInt();
        input.nextLine(); 
        System.out.print("Masukkan Mata Kuliah : ");
        dosen.mataKuliah = input.nextLine();

        System.out.println("\n--- HASIL DATA STUDENT ---");
        mhs.perkenalan();
        mhs.infoKuliah();

        System.out.println("\n--- HASIL DATA TEACHER ---");
        dosen.perkenalan();
        dosen.infoMengajar();

        input.close();
    }
}