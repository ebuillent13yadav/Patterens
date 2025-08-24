/*-------------INVERTED HALF PYRAMID (ROTATED BY 180 DEG)-----------------
                  *
                 **
                ***
               ****
 */


public class PATTERN5 {
    public static void main ( String args []){
        int n = 4;
        for ( int i = 1; i <= n; i++){
            //inner loop for spaces
            for ( int j = 1; j <= (n-i); j++){
                System.out.print(" ");
            }
            //inner loop for star
            for ( int j = 1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
