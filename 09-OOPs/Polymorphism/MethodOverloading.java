package OOPs.Polymorphism;

 class Calculator{
    void add(int a , int b){
        System.out.println(a+b);
    }

    void add(int a, int b, int c){
        System.out.println(a+b+c);
    }
    void add(double a , double b){
        System.out.println(a+b);
    }
}
public class MethodOverloading {
    public static void main(String args[]){
    Calculator c=new Calculator();
    c.add(2,5);
c.add(2,4,6);
c.add(2.45,5.3);

}
}

// Method Overloading = multiple methods having same name but different functions .
// in method overloading(compile time polymorphism ), at one thing has to be different :
// return type. but not always .
// parameters.
// number of arguments.
// order of parameters.