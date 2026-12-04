package Pert08;

class One {
    public void print_pbo(){
        System.out.println("Pemrograman Beorientasi Objek");
    }
}
// kelas dua untuk memperluas kelas satu
class Two extends One {
    public void print_for(){ 
        System.out.println("dengan JAVA"); 
    }
}

// Main class
public class SingleInheritance{
    // Main function
    public static void main(String[] args){
        Two p = new Two();
        p.print_pbo();
        p.print_for();
        p.print_pbo();
    }
}