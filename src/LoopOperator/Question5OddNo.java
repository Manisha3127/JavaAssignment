package LoopOperator;

public class Question5OddNo {
    public static void main(String[] args) {
        int n= 0 ;
        for(int i=1;i<=50;i++) {
            if(i%2!=0) {
                System.out.println(i);
                n= n+1 ;
            }
        }
        System.out.println("Total prime no. are "+n);
    }
}
