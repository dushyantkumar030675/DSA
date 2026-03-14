// import java.util.*;
// public class PairArray{
//     public static void Pair(int numbers[]){
//         int n = numbers.length;
//         for(int i =0; i<=n-1; i++){
//             for (int j= i+1; j<=n-1; j++){
//                 System.out.print(numbers[i]);
//                 System.out.println(numbers[j]);
//             }
//         }
//     }
//     public static void main(String args []){
//         int numbers[] = {2, 4, 6, 8, 10};
//         Pair(numbers);

//     }
// }
import java.util.*;
public class PairArray{
    public static void Pair(int numbers[]){
        int n = numbers.length;
        int tp = 0;
        for(int i =0; i<=n-1; i++){
            int current = numbers[i];
            for (int j= i+1; j<=n-1; j++){
               
                System.out.print("(" + current + "," + numbers[j] + ")");
                tp++;
            }
System.out.println(" ");
        }
        System.out.print("total pair  =" + tp );
    }
    public static void main(String args []){
        int numbers[] = {2, 4, 6, 8, 10};
        Pair(numbers);

    }
}