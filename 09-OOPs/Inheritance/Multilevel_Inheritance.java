package OOPs.Inheritance;

// Parent class
class Animal {
    void eat() {
        System.out.println("Animals can eat");
    }
}

// Child class
class Dog extends Animal {
    void bark() {
        System.out.println("Dog can bark");
    }
}

// Grandchild class
class Puppy extends Dog {
    void weep() {
        System.out.println("Puppy can weep");
    }
}

// Main class
public class Multilevel_Inheritance {
    public static void main(String[] args){
        Puppy p = new Puppy();

        p.eat();
        p.bark();
        p.weep();
    }
}

    

