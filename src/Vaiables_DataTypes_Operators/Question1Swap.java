package Vaiables_DataTypes_Operators;

public class Question1Swap {
    public static void main(String[] args) {
        int a= 45; int b= 78;
        System.out.println("Before swapping value of a is " +a) ;
        System.out.println("Before swapping value of b is " +b);
        a= a+b;
        b= a-b;
        a= a-b;
        System.out.println("After swapping value of a is " +a);
        System.out.println("After swapping value of b is " +b);
    }
}
