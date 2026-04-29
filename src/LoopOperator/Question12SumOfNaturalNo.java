package LoopOperator;

public class Question12SumOfNaturalNo {
    static void main() {
        int n = 1 ; int sum = 0 ;
        for(int i=1;i<=100;i++) {
            sum = sum+i ;
        }
        System.out.println("Sum of 1st 100 Natural no. is = "+sum);
        if(sum%2 ==0) {
            System.out.println("Sum is even");
        }
        else {
            System.out.println("Sum is odd");
        }
    }
}
