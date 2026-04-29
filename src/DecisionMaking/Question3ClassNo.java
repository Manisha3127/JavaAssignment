package DecisionMaking;

public class Question3ClassNo {
    public static void main(String[] args) {
        int marks= 60 ;
        if(marks>=90 && marks<=100){
            System.out.println("O (Outstanding)");
        }
        else if(marks>=75 && marks<90) {
            System.out.println("A");
        }
        else if(marks>=60 && marks<75) {
            System.out.println("B");
        }
        else if(marks>=45 && marks<60) {
            System.out.println("C");
        }
        else if(marks<45) {
            System.out.println("Fail");
        }
    }
}
