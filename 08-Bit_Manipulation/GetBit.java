//Get the 3rd bit (position = 2) of a number n. (n=5)

package BitManipulation;
import java.util.Scanner;
public class GetBit {
    public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number: ");
int n=sc.nextInt();
//Eg: n=5 .(0101)
System.out.println("Enter the position: ");
 int pos=  sc.nextInt();
 //Eg: pos=3 . (0)
 // or at pos =2 . (1)
 int BitMask= 1<<pos;

 if((BitMask & n)==0){
    System.out.println("Bit was Zero.");
 }else{
    System.out.println("Bit was One .");
 }
 sc.close();
    }
}
