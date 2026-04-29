package DecisionMaking;

public class Question9ElectricityBill {
    public static void main(String[] args) {
        double unit= 250 ; double Bill ;
        if(unit<=100) {
            Bill= unit*1.50 ;
            System.out.println("Bill is = "+Bill) ;
        }
        else if(unit>100 && unit<=200) {
            Bill= unit*2.50 ;
            System.out.println("Bill is = "+Bill);
        }
        else if(unit>200 && unit<=300) {
            Bill= unit*4.00 ;
            System.out.println("Bill is = "+Bill);
        }
        else if(unit>300) {
            Bill= unit*6.00 ;
            System.out.println("Bill is = "+Bill);
        }
    }
}