class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        int ans = 0;
        for (int i = 0; i < chars.length(); i++) {
            char c = chars.charAt(i);
            if (map.containsKey(c)) {
                int count = map.get(c);
                if (limits[i] >= count) {
                    ans += count;
                    limits[i]-=count;
                } else {
                    ans += limits[i];
                    limits[i]=0;
                }
            }

        }
        return ans;
    }
}