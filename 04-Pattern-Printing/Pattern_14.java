/* Print:
        1 
      2 1 2 
    3 2 1 2 3 
  4 3 2 1 2 3 4 
5 4 3 2 1 2 3 4 5 
*/

package PatternPriting;

public class Pattern_14 {
 public static void main(String[] args){
int n=5;
for(int i=0;i<=n;i++){
   // space
    for(int j=n-i;j>0;j--){
        System.out.print("  ");
    }
    // half number 
    for(int j=i;j>=1;j--){
        System.out.print(j +" " );
    }
    // second half of the number
    for(int j=2;j<=i;j++){
        System.out.print(j + " " );
    }
    System.out.println();
}
 }   
}
