// class Solution {
//     public long maxProduct(int[] nums) {
//         long pmod = 100000;
//         long nmod = -100000;
//         Arrays.sort(nums);
//         long max = 0;
//         int first = nums[0];
//         int sec = nums[1];
//         int last = nums[nums.length-1];
//         int slast = nums[nums.length-2];
//         max = Math.max(max,(long) first*sec*pmod);
//         max = Math.max(max,(long) first*sec*nmod);
//         max = Math.max(max,(long) last*slast*pmod);
//         max = Math.max(max,(long) last*slast*nmod);
//         max = Math.max(max,(long) first*last*pmod);
//         max = Math.max(max,(long) first*last*nmod);
//         return max;
//     }
// }

class Solution {
    public long maxProduct(int[] nums) {
        long max = Long.MIN_VALUE, smax = Long.MIN_VALUE;
        long min = Long.MAX_VALUE, smin = Long.MAX_VALUE;

        for (int num : nums) {
            if (num > max) {
                smax = max;
                max = num;
            } else if (num > smax) {
                smax = num;
            }

            if (num < min) {
                smin = min;
                min = num;
            } else if (num < smin) {
                smin = num;
            }
        }

        long pmod = 100000L;
        long nmod = -100000L;
        long ans = 0;

        ans = Math.max(ans, min * smin * pmod);
        ans = Math.max(ans, min * smin * nmod);

        ans = Math.max(ans, max * smax * pmod);
        ans = Math.max(ans, max * smax * nmod);

        ans = Math.max(ans, min * max * pmod);
        ans = Math.max(ans, min * max * nmod);

        return ans;
    }
}
