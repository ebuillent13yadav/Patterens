/*---------------------------PASCAL'S TRIANGLE--------------------------- 
                                 1
                                1 1
                               1 2 1
                              1 3 3 1
                             1 4 6 4 1
*/

public class PATTERN03{


    //FUNCTION TO CALCULATE FACTORIAL
    public static long fac(int a){
        long fact = 1;
        for ( int i = 1; i <= a; i++){
            fact *= i;
        }
        return fact;
    }


    //FACTORIAL TO CALCULATE nCr
    public static long combination( int n , int r){
        long comb = fac(n) / (fac(r) * fac(n-r));
        return comb;
    }


    public static void main(String args[]){
        int rows = 5;

        //outer loop
        for ( int i = 0; i < rows; i++){

            //inner loop for spaces
            for ( int j = rows - i; j > 1; j--){
                System.out.print(" ");
            }

            //inner loop for triangle
            for ( int j = 0; j <= i; j++){
                System.out.print(combination(i,j) + " ");
            }
            
            System.out.println();
        }
    }
}