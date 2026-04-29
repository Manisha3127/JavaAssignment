package DecisionMaking;

public class Question13Calculator {
    static void main() {
        int num1 = 20 ; int num2 = 5 ; char divi = '/' ; double answer= 0 ;
        switch(divi) {
            case '/' :
                answer = num1 / num2;
                if (num2 == 0) {
                    System.out.println("cannot be divided") ;
                }
                else {
                    System.out.println("answer is = "+answer);
                }
                break;
            case '+' :
                answer = num1 + num2 ;
                    System.out.println("answer is = " + answer);
                 break;
            case '-' :
                answer = num1 - num2;
                System.out.println("answer is = " +answer) ;
                break;
            case '*' :
                answer = num1 * num2;
                System.out.println("answer is = " +answer) ;
                break;
            default:
                System.out.println("unknown operator");
        }
    }
}
