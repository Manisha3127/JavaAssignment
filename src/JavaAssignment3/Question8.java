package JavaAssignment3;

public class Question8 {
    static void main(String[] args) {
        int[] arr = {10, 25, 38, 47, 56, 62, 71};
        int rev = arr.length;
        System.out.print("Original: ");
        for(int i=0;i<arr.length;i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.print("\nReversed: ");
        for (int j = rev-1; j>=0; j--) {
            System.out.print(arr[j]+" ") ;
        }
    }
}