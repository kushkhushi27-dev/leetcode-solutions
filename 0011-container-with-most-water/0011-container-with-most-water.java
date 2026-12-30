class Solution {
    public int maxArea(int[] height) {
        int maxArea=0;
        int area=0;
        int left=0;
        int right=height.length-1;
        while(left<=right){
            area=(right-left)*Math.min(height[left],height[right]);
            maxArea=Math.max(area,maxArea);
            if(height[left]<height[right]) left++;
            else right--;
        }
        return maxArea;
    }
}