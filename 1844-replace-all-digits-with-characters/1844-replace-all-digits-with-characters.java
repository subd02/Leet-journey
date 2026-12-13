class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for (int i = 0; i+1 < s.length(); i += 2) {
            char ch = s.charAt(i);
            int shiftBy = s.charAt(i + 1) - '0';
            char replaced = (char) (ch + shiftBy);
            sb.setCharAt(i + 1, replaced);
        }
        return sb.toString();
    }
}