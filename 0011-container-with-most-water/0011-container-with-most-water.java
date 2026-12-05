class Solution {
    public int maxArea(int[] nums) {
        int maxArea = -1;
        int left = 0, right = nums.length-1;

        while(left < right){
            // minimum hight 
            int min_height = Math.min(nums[left], nums[right]);

            // width 
            int width = right-left;

            // Max area 
            int area = min_height * width;
            maxArea = Math.max(maxArea, area);

            // jo chota h usse aage bhadenge bade ki khoj me 
            if(nums[left] < nums[right]) left++;
            else right--;
        }


        return maxArea;
    }
}