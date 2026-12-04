package Pert08;

class PBO {
    public void print_PBO(){ 
        System.out.println("Class PBO"); 
    }
}

class ControlStatement extends PBO {
    public void print_ControlStatement(){ 
        System.out.println("Class ControlStatement "); 
    }
}

class Encapsulation extends PBO {
    public void print_Encapsulation(){ 
        System.out.println("Class Encapsulation"); 
    }
}

class Inheritance extends PBO {
    public void print_Inheritance(){ 
        System.out.println("Class Inheritance"); 
    }
}

// Main Class
public class HierarchicalInheritance{
    public static void main(String[] args){
        ControlStatement obj_ControlStatement = new ControlStatement();
        obj_ControlStatement.print_PBO();
        obj_ControlStatement.print_ControlStatement();

        Encapsulation obj_Encapsulation = new Encapsulation();
        obj_Encapsulation.print_PBO();
        obj_Encapsulation.print_Encapsulation();

        Inheritance obj_Inheritance = new Inheritance();
        obj_Inheritance.print_PBO();
        obj_Inheritance.print_Inheritance();
    }
}