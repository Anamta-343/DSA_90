class linearsearch{
public static int LinearS(int[] arr,int t,int n){
    if(n<0){
        return -1;
    }
    if(arr[n]==t){
        return n;
    }
    else{
        return LinearS(arr, t, n-1);
    }
}
public static void main(String[] args){
            int[] arr={2,3,4,5,6,6,9};
            int t=3;
            System.out.println(LinearS(arr,t,arr.length-1));
        }
}