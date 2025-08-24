package Kadanes_Algorithm;

public class MaxSubArray53 {
     public static void main(String[] args) {
        int[] nums={-2,1,-3,4,-1,2,1,-5,4};
       int data= Max(nums);
       System.out.println(data);
        
    }

    public static int Max(int[] nums){
       int max=nums[0];
       int currentSum=0;

       for(int num:nums){
        currentSum=Math.max(num, currentSum+num);
        max=Math.max(max, currentSum);
       }
       return max;
    }
}
    

