class Solution {
    public int maxArea(int[] nums) {
        int maxArea = -1;
        int left = 0, right = nums.length-1;

        while(left < right){
            // minimum hight 
            int min_height = Math.min(nums[left], nums[right]);
            int weight = right-left;
            int area = min_height * weight;
            maxArea = Math.max(maxArea, area);

            if(nums[left] < nums[right]) left++;
            else right--;
        }


        return maxArea;
    }
}