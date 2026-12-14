//2D array.
package Arrays;
import java.util.Scanner;
public class Two_D_array {
   public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the number of rows of the array: ");
    int row=sc.nextInt();
    System.out.println("Enter the number of columns of the array: ");
    int column=sc.nextInt();
System.out.println("Enter the array: ");
int[][] arr=new int[row][column];
for(int i=0;i<row;i++){
    for(int j=0;j<column;j++){
    arr[i][j]=sc.nextInt();
}
}
System.out.println("Enter the element who's coordinates you wanna find:");
int x=sc.nextInt();

boolean found = false;
for(int i=0;i<row;i++){
    for(int j=0;j<column;j++){
        if(x==arr[i][j]){
            System.out.println(i + "," + j);
            found=true;
        }
    }
}
if(!found){
    System.out.println("Number does not exist int the array.");
}
sc.close();
   } 
}
