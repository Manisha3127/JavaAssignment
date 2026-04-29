package Vaiables_DataTypes_Operators;

public class Question2SumOfDigits {
    public static void main(String[] args) {
        int n = 4567; int sum = 0;
        while(n>0){
            sum = sum+( n % 10);
            n = n / 10;
        }
        System.out.println ("Sum of digits : " + sum);
         }

     }

