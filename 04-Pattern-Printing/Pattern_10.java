/* Print:
1
0 1
1 0 1
0 1 0 1
1 0 1 0 1
*/

package PatternPriting;

public class Pattern_10 {
  public static void main(String[] args){
    int n=5;

    //method 1
 /*    for(int i=1;i<=n;i++){
for(int j=1;j<=i;j++){
    if(i%2==0 && j%2!=0){
        System.out.print("0 ");
    }
    else if (i%2==0 && j%2==0){
        System.out.print("1 ");
    }
    else if (i%2!=0 && j%2==0){
        System.out.print("0 ");
    }
    else if(i%2!=0 && j%2!=0){
        System.out.print("1 ");
    }
}
System.out.println();
}
}
  */
//method 2
for(int i=1;i<=n;i++){
for(int j=1;j<=i;j++){
if ((i+j)%2==0){
    System.out.print("1 ");
}else{
    System.out.print("0 ");
}

}
System.out.println();
}

}
}