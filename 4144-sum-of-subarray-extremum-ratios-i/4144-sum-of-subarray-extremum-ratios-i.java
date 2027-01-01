class Solution {
    public double extremumRatioSum(int[] nums) {
        int si = 0;
        double ans = 0.0;
        while (si < nums.length) {
            int max= nums[si];
            int min = nums[si];
            int ei = si;
            while (ei < nums.length) {
                int curr = nums[ei];
                max = Math.max(curr, max);
                min = Math.min(curr, min);
                ans +=(double) max / min;
                ei++;
            }
            
            si++;
        }
        return ans;

    }
}