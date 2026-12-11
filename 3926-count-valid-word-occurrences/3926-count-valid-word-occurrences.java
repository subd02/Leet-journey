class Solution {
    private boolean isLower(char c) {
        return c >= 'a' && c <= 'z';
    }

    private boolean isJoinerHyphen(String s, int i) {
        return i > 0 && i + 1 < s.length() && isLower(s.charAt(i - 1)) && isLower(s.charAt(i + 1));
    }

    public int[] countWordOccurrences(String[] chunks, String[] queries) {
        String s = "";
        int[] ans = new int[queries.length];

        for (int i = 0; i < chunks.length; i++) {
            s += chunks[i];
        }
        StringBuilder sb = new StringBuilder();
        HashMap<String, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (isLower(c)) {
                sb.append(c);
            } else if (c == '-' && isJoinerHyphen(s, i)) {
                sb.append(c);
            } else {
                if (sb.length() > 0) {
                    String token = sb.toString();
                    map.put(token, map.getOrDefault(token, 0) + 1);
                    sb.setLength(0);
                }
            }
        }
        if (sb.length() > 0) {
            String token = sb.toString();
            map.put(token, map.getOrDefault(token, 0) + 1);
            sb.setLength(0);
        }
        for (int i = 0; i < queries.length; i++) {
            if (map.containsKey(queries[i])) {
                ans[i] = map.get(queries[i]);
            } else {
                ans[i] = 0;
            }
        }
        return ans;
    }
}