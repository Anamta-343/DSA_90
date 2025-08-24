package Array_1D;

public class copyarray {
    public static void main(String[] args){
        int[] arr={1,2,3,4};
        int[] res=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            res[i]=arr[i];
        }
        System.out.println("Copied Array :");
        for(int num:res){
        System.out.println(num+" ");
        }
    }   
}
