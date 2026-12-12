class Solution {
    public long maxProduct(int[] nums) {
        long pmod = 100000;
        long nmod = -100000;

        Arrays.sort(nums);
        long max = 0;

        int first = nums[0];
        int sec = nums[1];
        int last = nums[nums.length-1];
        int slast = nums[nums.length-2];

        max = Math.max(max,(long) first*sec*pmod);
        max = Math.max(max,(long) first*sec*nmod);

        max = Math.max(max,(long) last*slast*pmod);
        max = Math.max(max,(long) last*slast*nmod);

        max = Math.max(max,(long) first*last*pmod);
        max = Math.max(max,(long) first*last*nmod);



        return max;
        
    }
}