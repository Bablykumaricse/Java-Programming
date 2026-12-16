package OOPs.Polymorphism;

class Shape{
    void area(){
        System.out.println("The size of surface");
    }
}

class Circle extends Shape{
    void area(){
        System.out.println(" pi*r*r");
    }
}

class Rectangle extends Shape{
    void area(){
        System.out.println("Length * Breadth");
    }
}

class Triangle extends Shape{
    void area(){
        System.out.println("1/2 * base * height");
    }
}

public class MethodOverriding {
    public static void main(String args[]){
        Shape s= new Shape();
        s.area();
        Circle c= new Circle();
        c.area();
        Rectangle r = new Rectangle();
        r.area();
        Triangle t= new Triangle();
        t.area();
    }
}

// Method Overriding (run time polymorphism) = when   a subclass provides it's own specific implementation 
//                     for a method already defined in it's superclass . 
