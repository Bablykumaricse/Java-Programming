//sum of all array elements.

package Arrays;
import java.util.Scanner;
public class sum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array : ");
        int size=sc.nextInt();
        System.out.println("Enter the array : ");
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println();

        int sum=0;
        for(int i=0;i<size;i++){
            sum = sum + arr[i];
        }
        System.out.println(sum);
        sc.close();
    }
}
