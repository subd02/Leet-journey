class Solution {
    public int findMirrorException(int[] nums) {
        HashMap<Integer, Integer> map= new HashMap<>();
        
        for(int i=0; i<nums.length; i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i],1);
            }
        }
        for(int i=0; i<nums.length; i++){
            int rev=0;
            int curr=nums[i];
            while (curr != 0) {
                int digit = curr % 10;
                rev = rev * 10 + digit;
                curr /= 10;
            }
            if(!map.containsKey(rev)){
                return nums[i];
            }
        }
        return -1;
    }
}