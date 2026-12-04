package Pert08;

class Satu {
    // Method to print "Pemrograman Berorientasi Objek"
    public void print_pbo() {
        System.out.println("Pemrograman Berorientasi Objek");
    }
}
// Child class Dua inherits from class Satu
class Dua extends Satu {
    // Method to print "for"
    public void print_for() {
        System.out.println("dengan JAVA");
    }
}

// Child class Tiga inherits from class Dua
class Tiga extends Dua {
    // Method to print "Pemrograman Berorientasi Objek"
    public void print_lastgeek() {
        System.out.println("Pemrograman Berorientasi Objek");
    }
}

public class MultilevelInheritance{
    public static void main(String[] args){
        Tiga tiga = new Tiga();
        tiga.print_pbo();
        tiga.print_for();
        tiga.print_lastgeek();
    }
}