package Array_1D;

public class merge {
    public static void main(String[] args){
        int[] arr1={3,6,1,4};
        int[] arr2={2,8,9,5};
        int[] res= new int[arr1.length+arr2.length];

        for(int i=0; i<arr1.length;i++){
            res[i]=arr1[i];
        }
        for(int i=0;i<arr2.length;i++){
            res[i+arr1.length]=arr2[i];
        }
        for(int num:res){
            System.out.println(num+" ");
        }
    }
}
