public class TilingProblem {
    public static int TP(int n){
        // 2*n (Floor Size)
        // base case 
        if( n == 0 || n == 1){
            return 1;
        }
        // kaam

        // vertical choice 
        int fnm1 = TP(n-1);
        // horizontal choice
        int fnm2 = TP(n-2);
        int totWays = fnm1 + fnm2;
          return totWays;
    }
    public static void main (String args[]){
        System.out.println(TP(4));

    }
}
