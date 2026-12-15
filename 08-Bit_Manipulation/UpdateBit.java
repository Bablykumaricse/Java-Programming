//Update the second bit of a number  (n= 0101) to 1
package BitManipulation;
import java.util.Scanner;
public class UpdateBit {
   public static void main(String[] args){

    Scanner sc= new Scanner(System.in);
    System.out.println("Enter the number : ");
    int n = sc.nextInt();

    System.out.println("Enter the position ");
    int pos = sc.nextInt();

System.out.println("Enter the operation (0/1):");
int oper= sc.nextInt();

int BitMask= 1<<pos;
int NewNumber;

if (oper==1){
 NewNumber= BitMask|n;
}else{
    BitMask= ~(BitMask);
     NewNumber= BitMask &n;
}
System.out.println(NewNumber);
sc.close();
   }
}
