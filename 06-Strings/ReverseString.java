package Strings;
import java.util.Scanner;
public class ReverseString {
    public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter your Name: ");
String name=sc.nextLine();

//using StringBuilder().reverse().toString();
/* 
String rev=new StringBuilder(name).reverse().toString();
System.out.println(rev);
*/

//using loop.
String reverse="";
for(int i=name.length()-1;i>=0;i--){
reverse = reverse + name.charAt(i);
}
System.out.println(reverse);
sc.close();
    }
}
