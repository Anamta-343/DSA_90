package Binary_Search;

public class min_rotatedsorted {
    public static int Minrotated(int[] arr){
        int n=arr.length;
        int st=0;
        int end=n-1;
        while(st<=end){
            int mid=(st+end)/2;
            if(arr[end]<arr[mid]){
                st=mid+1;
            }
            else{
                end = mid;
            }
        }
        return arr[st];
    }
    public static void main(String[] args) {
        int [] arr={3,4,5,1,2};
        System.out.println(Minrotated(arr));
    }
}

    

