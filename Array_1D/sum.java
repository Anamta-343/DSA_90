package Array_1D;
public class sum{
    public static void main(String[] args){
    int[] arr1={3,9,2};
    int[] arr2={5,0,3};
    int[] sum=new int[arr1.length];

    for(int i=0;i<arr1.length;i++){
        sum[i]=arr1[i]+arr2[i];
    }
    System.out.println("SUM :");
    for(int num:sum){
        System.out.println(num+" ");
    }
}
}