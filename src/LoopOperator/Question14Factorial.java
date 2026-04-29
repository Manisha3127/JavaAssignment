package LoopOperator;

public class Question14Factorial {
    static void main() {
        int n = 10 ; long sum= 1 ;
        for(int i=1;i<=n;i++) {
            sum = sum*i ;
        }
        System.out.println("factorial of n=10 is = "+sum);

    }
}
