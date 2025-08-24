/*-------------------------BUTTERFLY---------------------- 
                           *      *
                           **    **
                           ***  ***
                           ********
                           ********
                           ***  ***
                           **    **
                           *      *
*/


public class PATTERN_4 {
    public static void main(String args[]){
        int n = 4;
        //outer loop 1
        for ( int i = 1; i <= n; i++){
            //inner loop 1 for stars
            for ( int j = 1; j <= i; j++){
                System.out.print("*");
            }
            //inner loop for spaces
            int spaces = 2*(n-i);
            for ( int j = 1; j <= spaces; j++){
                System.out.print(" ");
            }
            //inner loop 2 for stars
            for ( int j = 1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        //outer loop 2
        for (int i = n; i >= 1; i--){
            //inner loop 1 for stars
            for ( int j = i; j >= 1; j--){
                System.out.print("*");
            }
            //inner loop for spaces
            int spaces = 2*(n-i);
            for ( int j = 1; j <= spaces; j++){
                System.out.print(" ");
            }
            //inner loop 2 for stars
            for (int j = i; j >= 1; j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
