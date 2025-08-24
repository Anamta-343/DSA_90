package Array_1D;

public class compare {
    public static void main(String[] args){
    int[] arr1={2,7,1,5};
    int[] arr2={2,7,1,5};

    boolean  isequal=java.util.Arrays.equals(arr1,arr2);
    if(isequal){
        System.out.println("equal");
    }
    else{
         System.out.println("not equal");
    }
}
}
