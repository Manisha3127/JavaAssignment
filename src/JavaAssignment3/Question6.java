package JavaAssignment3;

public class Question6 {
    static void main() {
        int count = 0 ; int n = 1 ;
        for(int i= 1;i<=50;i++) {
            if(i%3==0 & i%5==0) {
                System.out.println("FizzBuzz");
                count = +1 ;
            }
            else if(i%3==0) {
                System.out.println("Fizz");
            }
            else if(i%5==0) {
                System.out.println("Buzz");
            }
            else {
                System.out.println(i);
            }
        }
        System.out.println("FizzBuzz count is "+count);
    }
}
