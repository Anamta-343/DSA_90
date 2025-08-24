package Array_1D;

public class unique {
    public static void main(String[] args){
        int[] arr1={1,2,3,4};
        int[] arr2={3,4,4,5};

        for(int i=0;i<arr1.length;i++){
            boolean data = true;
            for(int j=0;j<arr2.length;j++){
                if(arr1[i]==arr2[j]){
                    data = false;
                    // break;
                }
            }
            if(data==true){
                System.out.println(arr1[i]);
            }
        }
    }
    
}
