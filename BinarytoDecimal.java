import java.lang.Math;
public class BinarytoDecimal {
public static void BintoDec(int n){
  int pow = 0;
  int dec = 0;
  while (n>0){
    int LD = n%10;
    dec = dec + LD*(int)Math.pow(2, pow);
    pow++;
    n = n/10;
    }
    System.out.println("Decimal is " + dec);
}
public static void main (String [] args){
    BintoDec(101);
}
}
