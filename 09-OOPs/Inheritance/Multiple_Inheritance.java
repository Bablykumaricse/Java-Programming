package OOPs.Inheritance;

interface Animal {
    void eat();
}

interface Pet {
    void play();
}

class Dog implements Animal, Pet {

    public void eat() {
        System.out.println("Dog eats food");
    }

    public void play() {
        System.out.println("Dog plays with a ball");
    }
}

public class Multiple_Inheritance {

    public static void main(String[] args) {

        Dog d = new Dog();

        d.eat();
        d.play();
    }
}
