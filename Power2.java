public class Power2 {
    public static int optimizedPower(int a , int n){ 
        // o(n) -> o(log base2 n)
        if(n == 0){
            return 1;
        }
        // int halfPowerSqr = optimizedPower(a, n/2) * optimizedPower(a, n/2); // o(n)
        int halfPower = optimizedPower(a, n/2);
        int halfPowerSqr = halfPower * halfPower; // o(log base2 n)
        // n is odd
        if (n%2 !=0){
            halfPowerSqr = a*halfPowerSqr;
        }
        return halfPowerSqr;
    }
    public static void main(String args[]){
        int a = 2;
        int n = 10;
        System.out.println(optimizedPower(a, n));
    }
}
