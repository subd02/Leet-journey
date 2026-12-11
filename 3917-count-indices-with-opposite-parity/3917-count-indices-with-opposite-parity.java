class Solution {
    boolean isEven(int num){
        return num%2==0;
    }
    public int[] countOppositeParity(int[] nums) {
        int ans[]= new int[nums.length];
        
        for(int i=0; i<nums.length; i++){
            int count=0;
            for(int j=i+1; j<nums.length; j++){
                if(isEven(nums[i])){
                    if(!isEven(nums[j])){
                        count++;
                    }
                }
                if(!isEven(nums[i])){
                    if(isEven(nums[j])){
                        count++;
                    }
                }
            }
            ans[i]=count;
        }
        return ans;
    }
}