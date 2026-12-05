class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<>();
        int n = s.length();
        boolean[][] dp = new boolean[n + 1][n + 1];
        for(int i=0; i<=n;i++){
            Arrays.fill(dp[i],false);
        }
        for (String str : wordDict) {
            set.add(str);
        }
        dp[n][n]=true;
        // space optimization
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j >= 0; j--) {
                if (set.contains(s.substring(j, i + 1))) {
                    dp[i][j] = dp[i + 1][j] || dp[i + 1][i + 1];
                } else {
                    dp[i][j] = dp[i + 1][j];
                }
            }
        }
        return dp[0][0];
    }
}
