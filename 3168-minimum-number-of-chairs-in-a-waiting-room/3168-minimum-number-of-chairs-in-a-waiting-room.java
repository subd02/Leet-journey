class Solution {
    public int minimumChairs(String s) {
        int curr=0;
        int max=0;
        for(int i=0; i<s.length(); i++){
            char c= s.charAt(i);
            if(c=='E'){curr++;}else{curr--;}
            max=Math.max(max,curr);
        }
        return max;
    }
}