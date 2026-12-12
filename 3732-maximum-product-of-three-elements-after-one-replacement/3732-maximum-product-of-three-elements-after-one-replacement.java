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

        long a = max * smax;
        long b = min * smin;
        long c = min * max;

        return Math.max(Math.max(Math.abs(a), Math.abs(b)),
                        Math.abs(c)) * 100000L;
    }
}