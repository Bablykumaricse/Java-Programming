package OOPs.Abstraction;

abstract class Shape {
    abstract void CalculateArea();
}

 class Circle extends Shape{
    @Override
void CalculateArea(){
    System.out.println("pi*r*r");
}
}

class Rectangle extends Shape{
    @Override
    void CalculateArea(){
        System.out.println("length * breadth");
    }
}
public class Practice_2 {
    public static void main(String[] args){
        Shape circle = new Circle();
    Shape rectangle = new Rectangle();

    circle.CalculateArea();
    rectangle.CalculateArea();
    }
}
