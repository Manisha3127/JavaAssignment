package DecisionMaking;

public class Question15NoClassifier {
    static void main(String[] args) {
        int n1= -5, n2= 12,n3= 0,n4= -3,n5= 8,n6= 0,n7= 15,n8= -9,n9= 4,n10= 0 ;
        int n= 0 ;
        int positive= 0 ; int negative= 0 ; int zero= 0 ;
        for(int i=1;i>=10;i++) {
            switch(i) {
                case 1:
                    n= n1 ;
                    break;
                case 2:
                    n= n2 ;
                    break;
                case 3:
                    n= n3 ;
                    break;
                case 4:
                    n= n4 ;
                    break;
                case 5:
                    n= n5 ;
                    break;
                case 6:
                    n= n6 ;
                    break;
                case 7:
                    n= n7 ;
                    break;
                case 8:
                    n= n8 ;
                    break;
                case 9:
                    n= n9 ;
                    break;
                case 10:
                    n= n10 ;
                    break;
            }
        } if(n>0) {
            positive= +1 ;
        }
        else if(n<0) {
            negative= +1 ;
        }
        else if(n==0) {
            zero= +1 ;
        }
        System.out.println("Positive no."+positive);
        System.out.println("Negative no."+negative);
        System.out.println("zero count is "+zero);
    }
}
