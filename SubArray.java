import java.util.*;
public class SubArray{
    public static void sub(int numbers[]){
        int n = numbers.length ;
        int ts = 0;
        for(int i = 0 ; i < n; i++){
            int start = i;
            for (int j=i; j < n; j++){
                int end = j;
                for (int k = start; k<=end ; k++){ //print 
                System.out.print(numbers[k]+" ");   //subarray
                }
                ts++;
                System.out.println("");
                
            }
            System.out.println("");
           
        }
         System.out.println("total subarray =" +ts);
    }
    public static void main (String args[]){
        int numbers[]={2, 4, 6, 8, 10};
        sub(numbers);
    }
}