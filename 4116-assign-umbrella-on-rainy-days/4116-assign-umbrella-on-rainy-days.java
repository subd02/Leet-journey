class Solution {
    public String[] assignUmbrella(int[] rain) {

        String[] ans = new String[rain.length];
        int aliceCount = 0;
        int bobCount = 0;
        for (int i = 0; i < rain.length - 1; i++) {

            if (rain[i] == 0) {
                ans[i] = "None";
            } else if ((rain[i] == 1 && rain[i + 1] == 1) && bobCount >= aliceCount) {
                aliceCount++;
                ans[i] = "Alice";
            } else if ((rain[i] == 1 && rain[i + 1] == 1) && bobCount < aliceCount) {
                bobCount++;
                ans[i] = "Bob";
            } else if (rain[i] == 1 && rain[i + 1] == 0) {
                bobCount++;
                ans[i] = "Bob";
            } else {
                ans[i] = "Alice";
                aliceCount++;
            }

        }
        ans[ans.length - 1] = rain[rain.length - 1] == 1 ? "Bob" : "None";
        return ans;
    }
}