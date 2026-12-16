class Solution {
    public int largestInteger(int n, int s) {
        if(s>9*n){
            return -1;
        }
        if(s==0){
            return 0;
        }
        int ans=0;
        while(s>0){
            int i= Math.min(s,9);
            ans= (ans*10)+i;
            s-=i;
            n--;
        }
        while(n>0){
            ans*=10;
            n--;
        }
        return ans;
    }
}