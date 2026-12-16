package OOPs.Abstraction;


 abstract class Vehicle{
   abstract void start();
   abstract void stop();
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

public class Practice_4 {
    public static void main(String[] args){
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
