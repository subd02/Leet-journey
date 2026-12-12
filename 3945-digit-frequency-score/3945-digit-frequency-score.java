class Solution {
    public int digitFrequencyScore(int n) {
        HashMap<Integer, Integer> map = new HashMap<>();

        String str = Integer.toString(n);
        int[] digits = new int[str.length()];
        for (int i = 0; i < str.length(); i++) {
            digits[i] = str.charAt(i) - '0';
        }
        for(int i=0; i<digits.length; i++){
            map.put(digits[i], map.getOrDefault(digits[i], 0) + 1);
        }
        int ans=0;
        for(int i=0; i<digits.length; i++){
            ans+= digits[i]*map.get(digits[i]);
            map.put(digits[i], 0);
        }
        return ans;
    }
}