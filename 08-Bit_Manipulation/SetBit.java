//Set the 2nd bit (Position =1) of a number n. ( n= 0101)(5)

package BitManipulation;
import java.util.Scanner;

public class SetBit {
public static void main(String[] args){
Scanner sc= new Scanner(System.in);
System.out.println("Enter the number: ");
int n = sc.nextInt();

System.out.println("Enter the position: ");
int pos=sc.nextInt();

int BitMask = 1<<pos;

int NewNumber = BitMask |n;
System.out.println(NewNumber);

sc.close();
}
}
 
/*
we get to decide one position in the original bit number to set as one. 
here original number is 0101 (5)
  we set 0001 to 0010  (lest shift 1 to pos 1)
  and then ORed them . 
        0101
        0010
result  0111  
which is 7.                      
*/