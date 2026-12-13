/* Print Butterfly Pattern.
*             *
* *         * *
* * *     * * *
* * * * * * * *
* * * * * * * *
* * *     * * *
* *         * *
*             *
*/

package PatternPriting;

public class Pattern_11 {
    public static void main(String[] args){
        int n=8;
        //upper half
        for(int i=1;i<=n/2;i++){
            //star
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            //space
            for(int k=1;k<=(n-2*i);k++){
System.out.print("  ");
            }
            //star
            for(int l=1;l<=i;l++){
                System.out.print("* ");
        }
        System.out.println();
   }
   //lower half
            for(int a =n/2;a>0;a--){
                for(int b=1;b<=a;b++){
                    System.out.print("* ");
                }
                for(int c=(n-2*a);c>0;c--){
                    System.out.print("  ");
                }
                for(int d=1;d<=a;d++){
                    System.out.print("* ");
                }
                System.out.println();
            }          


}
}
