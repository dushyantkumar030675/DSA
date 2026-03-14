import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        System.out.println("Enter a number to find its factorial:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        System.out.println("Factorial of " + n + " is: " + factorial);
    }
}
