package OOPs.Inheritance;

class A {
    void displayA() {
        System.out.println("Class A");
    }
}

class B extends A {
    void displayB() {
        System.out.println("Class B");
    }
}

class C extends A {
    void displayC() {
        System.out.println("Class C");
    }
}

class D extends B {
    void displayD() {
        System.out.println("Class D");
    }
}

public class Hybrid_Inheritance{
    public static void main(String[] args) {

        D obj = new D();

        obj.displayA();
        obj.displayB();
        obj.displayD();

        C obj2 = new C();
        obj2.displayA();
        obj2.displayC();
    }
}
