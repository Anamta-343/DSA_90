package Binary_Search;

public class binary_search {
    public static int binarysearch(int[] arr,int target){
        int n=arr.length;
        int st=0;
        int end=n-1;
        while(st<=end){
            int mid=(st+end)/2;
            if(target==arr[mid]){
                return mid;
            }
            else if(target>arr[mid]){
                st=mid+1;
            }
            else{
                end=mid-1;
            }
        }
   
        return -1;    
    }
    public static void main(String[] args){
        int[] arr={1,2,3,4,5};
        int target = 2;
        System.out.println(binarysearch(arr,target));
    }
    
}
