package Array;
public class maximum{
    public static void main(String[] args) {
        int[] arr={4,6,2};
        int[] arr1={7,2,9};
        int max=0;
        int max1=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println(max);

        for(int j=0;j<arr1.length;j++){
            if(arr1[j]>max1){
                max1=arr1[j];
            }
        }
        System.out.println(max1);

        if(max1>max){
        System.out.println(max1);
       }
       else{
        System.out.println(max);
       }
    }
}