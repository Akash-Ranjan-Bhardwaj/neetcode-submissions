class Solution {
    private int fnx(int i, int j, String word1, String word2,int[][] dp) {
        int n = word1.length();
        int m = word2.length();
        if (j == m) {
            return  n - i;
        }
        if(i==n){
            return m-j;
        }

        if(i<=n-1 && dp[i][j]!=-1) return dp[i][j];
        if(i<=n-1 && word1.charAt(i)== word2.charAt(j)){
            return dp[i][j]=fnx(i+1,j+1,word1, word2,dp);
        }
        // a->insert
        int a = fnx(i, j + 1,word1, word2,dp) + 1;
        int b= (int)1e9;
        int c=b;
        if (i <= n - 1) {
            // b-> replace
            b = fnx(i + 1, j + 1,word1, word2,dp) + 1;

            // c-> delete
            c = fnx(i + 1, j,word1, word2,dp) + 1;
        }

        return dp[i][j]=Math.min(a, Math.min(b, c));
    }

    public int minDistance(String word1, String word2) {
        int[][] dp = new int[word1.length()][word2.length()];
        for(int [] row: dp){
            Arrays.fill(row, -1);
        }
        return fnx(0, 0, word1, word2,dp);
    }
}
