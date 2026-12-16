package OOPs.Polymorphism;

class Notification{
    void send(){
        System.out.println("Notification sent");
    }
   }

class EmailNotification extends Notification{
    @Override
    void send(){
        System.out.println("Start the EmailNotification");
    }
    }

class SMSNotification extends Notification{
     @Override
    void send(){
        System.out.println("SMSNotification sent ");
    }
}

class PushNotification extends Notification{
    @Override
    void send(){
        System.out.println("PushNotification sent");
    }
    }
public class Practice_2 {
    public static void main(String args[]){
    Notification[] notification = new Notification[3];

    notification[0] = new EmailNotification();
    notification[1] = new SMSNotification();
    notification[2] = new PushNotification();

for ( int i=0 ; i< notification.length; i++){
    notification[i].send();
}
}
}