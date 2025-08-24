package Array_1D;

public class maxfrom2 {
    public static void main(String[] args){
    int[] arr1={3,7,1};
    int[] arr2={4,8,5};
    int maximum=Integer.MIN_VALUE;
    for(int num1:arr1){
        if(num1>maximum){
            maximum=num1;
        }
    }
    for(int num2:arr2){
        if(num2>maximum){
            maximum=num2;
        }
    }
    System.out.println(maximum);
}
}
