class Solution {
    boolean f(int i, int j, String s, String p, int[][] dp) {
        if (j == p.length()) return i == s.length();

        if (i == s.length()) {
            if (j + 1 < p.length() && p.charAt(j + 1) == '*')
                return f(i, j + 2, s, p, dp);
            return false;
        }

        if (dp[i][j] != -1) return dp[i][j] == 1;

        boolean ans = false;

        if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
            // zero occurrences
            if (f(i, j + 2, s, p, dp)) {
                ans = true;
            } else {
                // one or more occurrences
                for (int k = i; k < s.length()
                        && (p.charAt(j) == '.' || s.charAt(k) == p.charAt(j)); k++) {
                    if (f(k + 1, j + 2, s, p, dp)) {
                        ans = true;
                        break;
                    }
                }
            }
        } else if (p.charAt(j) == '.' || s.charAt(i) == p.charAt(j)) {
            ans = f(i + 1, j + 1, s, p, dp);
        }

        dp[i][j] = ans ? 1 : 0;
        return ans;
    }

    public boolean isMatch(String s, String p) {
        int[][] dp = new int[s.length()][p.length()];
        for (int[] row : dp) Arrays.fill(row, -1);
        return f(0, 0, s, p, dp);
    }
}