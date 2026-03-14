import java.util.*;
public class palindrome{
    public static boolean checkpalindrome(String str){
        int n = str.length();
        for(int i = 0 ; i< str.length()/2; i++){
            if(str.charAt(i) != str.charAt(n-i-1)){
                // not palindrome
               return false;
            }
            
        }
        return true;
    }
    public static void main(String args[]){
        System.out.println("Enter the string ");
        String str;
        Scanner sc = new Scanner(System.in);
        str = sc.nextLine();
        checkpalindrome(str);
        System.out.println(checkpalindrome(str));
    }
}