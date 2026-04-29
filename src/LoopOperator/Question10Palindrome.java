package LoopOperator;

public class Question10Palindrome {
   public static void main(String[] args) {
       int n= 1221 ; int reverse =0 ;
       int reversed = n ;
       for(int i=1;i<=4;i++) {
           reverse= reverse * 10 + n%10 ;
           n = n/10 ;
       }
       System.out.println(reverse);
       if(reversed == reverse) {
           System.out.println("Number is palindrome");
       }
    }
}
