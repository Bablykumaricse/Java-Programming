// Clear the 3rd Bit of a number n= 0101.
package BitManipulation;
import java.util.Scanner;
// clearbit : to clear or to make a bit 0 at any position of any number .
public class ClearBit {
    public static void main(String[] args){
 
        Scanner sc= new Scanner (System.in);
            System.out.println("Enter the number:");
int n= sc.nextInt();

System.out.println("Enter the position:");
int pos= sc.nextInt();


int BitMask = 1<<pos;
BitMask= ~(BitMask);

int NewNumber = BitMask &n;
System.out.println(NewNumber);
sc.close();
    }
}

/*
we get to decide one position in the original bit number to set as Zero. 
here original number is 0101 (5)
  we set 0001 to 0100  (lest shift 1 to pos 2)
  then we invert the numbe by NOT,resulting : 0100 --> 1011
  and then ANDed them . 
        0101
        1011
result  0001 
which is 1.                      
*/