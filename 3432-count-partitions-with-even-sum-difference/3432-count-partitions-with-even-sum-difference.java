class Solution {
    public int countPartitions(int[] nums) {
        int count=0;
        int n= nums.length;
        int sum=0;
        for(int i=0; i<nums.length; i++){
            sum+=nums[i];
        }
        if(sum%2!=0){
            return 0;
        }
        return n-1;
    }
}