/* Print:
      *
    * * *
  * * * * *
* * * * * * *
* * * * * * *
  * * * * *
    * * *
      *
     
   
*/

package PatternPriting;

public class Pattern_15 {
    public static void main(String[] args){
        int n=8;
        //for first half
        for(int i=1;i<=n/2;i++){
          //for space
            for(int j=n/2-i; j>0;j--){
                System.out.print("  ");}

            // for *
            for(int j=1;j<=2*i-1;j++){
            System.out.print("* ");}

            System.out.println();
        }

        //for second half
for(int i=n/2;i>0;i--){
   //for space
      for(int j=n/2-i; j>0;j--){
                System.out.print("  ");}

            // for *
            for(int j=1;j<=2*i-1;j++){
            System.out.print("* ");}

            System.out.println();
   }
}
    }

