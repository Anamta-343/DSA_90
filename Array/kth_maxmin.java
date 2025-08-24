package Array;
import java.util.Scanner;

public class kth_maxmin {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter k:");
        int k = sc.nextInt();

        int previousMax = Integer.MAX_VALUE;
        int kthMax = Integer.MIN_VALUE;

        for(int i=0; i<k; i++){
            int max = Integer.MIN_VALUE;
            for(int j=0; j<arr.length; j++){
                if(arr[j] > max && arr[j] < previousMax){
                    max = arr[j];
                }
            }
            kthMax = max;
            previousMax = max;
        }

        System.out.println(k + "-th largest element: " + kthMax);
    }
}

   
    
    
    


