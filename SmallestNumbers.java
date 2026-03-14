import java.util.*;
public class SmallestNumbers{
    public static int getSmallestNumbers( int numbers[]){
        int smallest = Integer.MAX_VALUE; // for -infinity
        for(int i = 0; i<numbers.length; i++){
            if(smallest>numbers[i]){
                smallest = numbers[i];
            }
        }
        return smallest;
    }
    public static void main (String [] args){
        int numbers[] = {1, 2, 6, 3, 0};
        System.out.println("number is smallest in given this an array :" + getSmallestNumbers(numbers));
    }
}