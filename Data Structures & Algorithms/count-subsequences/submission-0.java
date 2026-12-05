class Solution {

    private int fnx(int i, int j,String s, String t, int[][] dp){
        
        if(j== t.length()){
            return 1;
        }
        if(i==s.length()){
            return 0;
        }
        if(dp[i][j]!=-1) return dp[i][j];
        
        int take=0;
        if(s.charAt(i)== t.charAt(j)){
           take = fnx(i+1, j+1,s,t,dp);
        }
        int notTake= fnx(i+1, j,s,t,dp);

        return dp[i][j]=take+notTake;
    }

    public int numDistinct(String s, String t) {

        int[][] dp= new int[s.length()][t.length()];

        for(int[] row:dp){
            Arrays.fill(row,-1);
        }

        return fnx(0,0,s,t,dp);
    }
}
