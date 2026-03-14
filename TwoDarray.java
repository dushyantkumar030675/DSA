import java.util.*;
public class TwoDarray{
    public static void inputArray(int matrix[][], int n, int m, Scanner sc){
        System.out.println("Enter the elements for the " + n + "x" + m + " matrix:");
        for (int i=0 ; i<n; i++){
            for (int j = 0; j<m; j++){
                matrix [i][j] = sc.nextInt();
            }
        }
    }

    public static void printArray(int matrix[][], int n, int m) {
        System.out.println("The matrix is:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String args[]){
        int matrix[][] = new int [3][3];
        int n= 3 , m= 3;
        Scanner sc = new Scanner(System.in);
        inputArray(matrix, n, m, sc);
        printArray(matrix, n, m);
    }
}