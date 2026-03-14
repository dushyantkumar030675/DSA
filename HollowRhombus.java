public class HollowRhombus {
    /**
     * Print a hollow rectangle of size n x m (rows x cols).
     */
    public static void HR(int n, int m) {
        if (n <= 0 || m <= 0) {
            System.out.println("Invalid dimensions. n and m must be > 0");
        } else {
            for (int i = 1; i <= n; i++) {
                 // spaces
            for (int j = 1; j <= n-i; j++) {
                System.out.print(" ");
            }
                if (i == 1 || i == n) {
                    // top or bottom row: print m stars
                    for (int j = 1; j <= m; j++) {
                        System.out.print("*");
                    }
                } else {
                    if (m == 1) {
                        // single column
                        System.out.print("*");
                    } else {
                        // middle rows: star, spaces, star
                        System.out.print("*");
                        for (int j = 1; j <= m - 2; j++) {
                            System.out.print(" ");
                        }
                        System.out.print("*");
                    }
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        HR(7, 8);
    }
}