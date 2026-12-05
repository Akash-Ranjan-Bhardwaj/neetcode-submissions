class Solution {
    boolean f(int i, int j, String s, String p, int[][] dp) {
        if (j == p.length())
            return i == s.length(); // pattern over: string must be over too

        if (i == s.length()) { // string over: rest of pattern must be like a*b*c*
            if (j + 1 < p.length() && p.charAt(j + 1) == '*')
                return f(i, j + 2, s, p, dp);
            return false;
        }
        if (dp[i][j] != -1) {
            return dp[i][j] == 0 ? false : true;
        }

        if ((j + 1 <= p.length() - 1) && (p.charAt(j + 1) == '*')) {
            if (f(i, j + 2, s, p, dp)) {
                dp[i][j] = 1;
                return true;
            }

            if (p.charAt(j) == '.') {
                for (int k = i; k <= s.length() - 1; k++) {
                    if (f(k + 1, j + 2, s, p, dp)) {
                        dp[i][j] = 1;
                        return true;
                    }
                }
            } else {
                for (int k = i; k <= s.length()-1 && s.charAt(k) == p.charAt(j); k++) {
                    if (f(k + 1, j + 2, s, p, dp)) {
                        dp[i][j] = 1;
                        return true;
                    }
                }
            }

        } else if (p.charAt(j) == '.') {
            dp[i][j] = f(i + 1, j + 1, s, p, dp) == true ? 1 : 0;
            return dp[i][j] == 1 ? true : false;

        } else if (s.charAt(i) == p.charAt(j)) {
            dp[i][j] = f(i + 1, j + 1, s, p, dp) == true ? 1 : 0;
            return dp[i][j] == 1 ? true : false;
        }
        dp[i][j] = 0;
        return false;
    }

    public boolean isMatch(String s, String p) {
        int[][] dp = new int[s.length()][p.length()];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return f(0, 0, s, p, dp);
    }
}
