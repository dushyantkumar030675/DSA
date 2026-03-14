import java.util.Scanner;   
public class EvenOdd {
    public static void main(String[] args) {
       System.out.println("How many integers to read:");
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int odd = 0 , even = 0;
       for (int i = 0; i < n; i++) {
           System.out.println("Enter an integer:");
           int num = sc.nextInt();
           if (num % 2 == 0) {
               even++;
           } else {
               odd++;
           }
       }
       System.out.println("Number of even integers: " + even);
       System.out.println("Number of odd integers: " + odd);
    }
}
