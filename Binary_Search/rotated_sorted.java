package Binary_Search;

public class rotated_sorted {
    public static int rotatedsorted(int[] arr,int target){
        int n=arr.length;
        int st=0;
        int end=n-1;
        while(st<=end){
            int mid=(st+end)/2;
            if(target==arr[mid]){
                return mid;
            }
            else if(arr[st]<=arr[mid]){
                if(arr[st]<=target && target<arr[mid]){
                    end=mid-1;
                }
                else{
                    st=mid+1;
                }

            }
            else{
                if (arr[mid] <target && arr[end]>=target){
                    st=mid+1;
                }
                else{
                    end=mid-1;
                }
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int[] arr={4,5,6,7,0,1,2};
        int target=0;
        System.out.println(rotatedsorted(arr,target));
    }
    
}

    

