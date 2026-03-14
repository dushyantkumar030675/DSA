import java.util.*;
public class LargestNumbers{
    public static int getLargestNumbers( int numbers[]){
        int largest = Integer.MIN_VALUE; // for -infinity
        for(int i = 0; i<numbers.length; i++){
            if(largest<numbers[i]){
                largest = numbers[i];
            }
        }
        return largest;
    }
    public static void main (String [] args){
        int numbers[] = {1, 2, 6, 3, 5};
        System.out.println("number is largest in given this an array :" + getLargestNumbers(numbers));
    }
}