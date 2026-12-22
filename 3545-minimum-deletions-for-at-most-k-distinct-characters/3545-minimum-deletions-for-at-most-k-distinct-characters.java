class Solution {
    public int minDeletion(String s, int k) {
        ArrayList<Integer> freq= new ArrayList<>(Collections.nCopies(26, 0));
        for(int i=0; i<s.length(); i++){
            char c= s.charAt(i);
            int idx= c-'a';
            freq.set(idx, freq.get(idx)+1);
        }
        Collections.sort(freq);
        int dis= 0;
        for(int i=0; i<freq.size(); i++){
            if(freq.get(i)!=0){
                dis++;
            }
        }
        int d= dis-k;
        if(d<=0){
            return 0;
        }
        int ans=0;
        for(int i=0; i<freq.size() && d>0; i++){
            int count=freq.get(i);
            if(count>0){
                ans+=count;
                d--;
            }
        }
        return ans;
    }
}