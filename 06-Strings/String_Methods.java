package Strings;
public class String_Methods {
    public static void main(String[] args){
        //string length.
        String txt="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        System.out.println("The length of the txt string is :" + txt.length());

// To change the upper to lower case and vice-versa
// toUpperCase() and toLowerCase().
System.out.println(txt.toLowerCase());

//Finding a character in a string (counts whitespace too)
//indexOf().
String message="Please locate where the 'locate' occurs!";
System.out.println(message.indexOf("locate"));

//To find a chatacter at a specific index.
//charAt().
System.out.println(txt.charAt(15));

//Comparing Strings.
//equals().
String a= "Hello";
String b = "Hello";
String c= "Namaste";

System.out.println(a.equals(b));
System.out.println(a.equals(c));

    }
}
