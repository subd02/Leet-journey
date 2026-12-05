class Solution {
    public boolean isPalindromic(String s) {
        String[] binaryArray = new String[s.length()];

        for (int i = 0; i < s.length(); i++) {
            int ascii = (int) s.charAt(i);
            String binary = String.format("%8s", Integer.toBinaryString(ascii)).replace(' ', '0');
            
            binaryArray[i] = binary;
        }
        String ans="";
        for(int i=0; i<binaryArray.length; i++){
            ans+=binaryArray[i];
        }
        int start=0;
        int end= ans.length()-1;
        while(start<=end){
            if(ans.charAt(start)!=ans.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}