package OOPs.Polymorphism;

// Create parent class vehicle and child class bike bus and car . 
// Create a vehicle array &store different vehicle objects in it.call them using loop.
class Vehicle{
    void start(){
        System.out.println("Start the vehicle");
    }
    void stop(){
        System.out.println("Stop the vehicle");
    }
}

class Car extends Vehicle{
    @Override
    void start(){
        System.out.println("Start the car");
    }
     @Override
    void stop(){
        System.out.println("Stop the car");
    }
}

class Bike extends Vehicle{
     @Override
    void start(){
        System.out.println("Start the Bike ");
    }
     @Override
    void stop(){
        System.out.println("Stop the Bike");
    }
}

class Bus extends Vehicle{
     @Override
    void start(){
        System.out.println("Start the Bus");
    }
     @Override
    void stop(){
        System.out.println("Stop the Bus");
    }
}
public class Practice_1 {
    public static void main(String args[]){

        Vehicle[] vehicles = new Vehicle[3];

        vehicles[0]= new Car();
        vehicles[1]= new Bike();
        vehicles[2]= new Bus();


     for ( int i=0 ; i< vehicles.length; i++){
        vehicles[i].start();
          vehicles[i].stop();
     }  
}
}
/*  example : Parent[] objects =new Parent[3];
              objects[0] = new Child1();
              objects[1] = new Child2();
              objects[2] = new Child3();

              for (int i =0; i< objects.lenght; i++){
              objects[i].method();
              }
              */ 