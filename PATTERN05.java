/*--------------------------INVERTED HALF PYRAMID-----------------------------
                            1 1 1 1 1
                            2 2 2 2
                            3 3 3
                            4 4
                            5
 */


public class PATTERN05 {
    public static void main(String args[]){
        int n = 5;
        //outer loop
        for ( int i = 1; i <= n; i++){
            //inner loop
            for ( int j = (n-i+1); j >= 1; j--){
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
