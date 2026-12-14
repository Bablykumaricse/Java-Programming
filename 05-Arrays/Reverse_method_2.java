package Arrays;
import java.util.Scanner;
public class Reverse_method_2 {
    public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the size of the array : ");
int size=sc.nextInt();
int[] arr = new int[size];
System.out.println("enter the array: ");
for(int i=0;i<size;i++){
    arr[i]=sc.nextInt();
}
for(int i=0;i<size;i++){
    System.out.print(arr[i] + " ");
}
System.out.println();

int[] rev=new int[size];
for(int i=0;i<size;i++){
    rev[i]=arr[size-1-i];
}
for(int i=0;i<size;i++){
    System.out.print(rev[i] + " ");
}
sc.close();
    }
}
