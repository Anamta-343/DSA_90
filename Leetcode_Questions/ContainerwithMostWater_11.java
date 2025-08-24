package Leetcode_Questions;

public class ContainerwithMostWater_11 {
     public static void main(String[] args) {
        int[] height = {1,8,6,2,5,4,8,3,7};
        int result = maxArea(height);
        System.out.println("Maximum Area: " + result);
    }
    public static int maxArea(int[] height) {
        int maxArea=0;

        for(int i=0;i<height.length;i++){
            for(int j=i+1;j<height.length;j++){
                int ht=Math.min(height[i],height[j]);
                int width=j-i;
                int area=ht*width;
                 maxArea=Math.max(area,maxArea);
            }
        }
        return maxArea;
}
    
}
