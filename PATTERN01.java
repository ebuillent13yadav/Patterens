/*--------------------HOLLOW BUTTERFLY--------------------
                      *      *
                      **    **
                      * *  * *
                      *  **  *
                      *  **  *
                      * *  * *
                      **    **
                      *      *
 */


public class PATTERN01 {
    public static void main(String args[]){
       int n = 4;
       //outer loop upper part
       for ( int i = 1; i <= n; i++){
        //inner loop left part
        for ( int j = 1; j <= i; j++){
            if ( j == 1 || j == i){
                System.out.print("*");
            } else {
                System.out.print(" ");
            }
        }
        //inner loop for spaces
        int spaces = (n-i)*2;
        for ( int j = 1; j <= spaces; j++){
            System.out.print(" ");
        }
        //inner loop left part
        for ( int j = 1; j <= i; j++){
            if ( j == 1 || j == i){
                System.out.print("*");
            } else {
                System.out.print(" ");
            }
        }
        System.out.println();
       }
       //outer loop lower part
       for ( int i = n; i >= 1; i--){
        //inner loop left part
        for ( int j = 1; j <= i; j++){
            if ( j == 1 || j == i){
                System.out.print("*");
            } else {
                System.out.print(" ");
            }
        }
        //inner loop for spaces
        int spaces = (n-i)*2;
        for ( int j =1; j<= spaces; j++){
            System.out.print(" ");
        }
        //inner loop left part
        for ( int j = 1; j <= i; j++){
            if ( j == 1 || j == i){
                System.out.print("*");
            } else {
                System.out.print(" ");
            }
        }
        System.out.println();
       }
    }
}
