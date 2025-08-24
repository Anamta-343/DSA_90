public class binarysearch {
    public static int BinaryS(int[] arr,int t,int low,int high){
        if(low>high){
            return -1;
        }
        int mid=(low+high)/2;
        if(arr[mid]==t){
            return mid;
        }
        else if(t<arr[mid]){
            return BinaryS(arr,t,low,mid-1);
        }
        else{
            return BinaryS(arr,t,mid+1,high);
        }
    }
        public static void main(String[] args){
            int[] arr={2,3,4,5,6,6,9};
            int t=4;
            System.out.println(BinaryS(arr,t,0,arr.length-1));
        }
    }