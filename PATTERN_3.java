/*--------------------PALINDROMIC NUMBER PYRAMID----------------------
                            1
                           212
                          32123
                         4321234
                        543212345
 */


public class PATTERN_3 {
    public static void main(String args[]){
        int n = 5;
        for ( int i = 1; i <= n; i++){
            //inner loop for spaces
            for ( int j = 1; j <= (n-i); j++){
                System.out.print(" ");
            }
            //inner loop for numbers part 1
            for ( int j = i; j >= 1; j--){
                System.out.print(j);
            }
            //inner loop for numbers part 2
            for ( int j = 2; j <= i; j++){
                    System.out.print(j);
            }
            System.out.println();
        }
    }
}
