package OOPs.Abstraction;

abstract class Animal{
   abstract  void sound();
}
 
class Dog extends Animal{
    @Override
    void sound(){
         System.out.println("Dog barks.");
   }
    }
 class Cat extends Animal{
    @Override
    void sound(){
System.out.println("Cat meows.");
    }
 }


public class Practice_1 {
    public static void main(String args[]){
        Animal dog = new Dog();
    Animal cat = new Cat();

    dog.sound();
    cat.sound();
    }
}
