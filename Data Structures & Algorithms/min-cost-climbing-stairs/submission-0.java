class Solution {

    private int f(int ind, int[] cost, int[] dp){
        if(ind>=cost.length) return 0;

        if(dp[ind]!=-1) return dp[ind];

        return dp[ind]= cost[ind]+ Math.min(f(ind+1, cost, dp), f(ind+2, cost, dp));
    }

    public int minCostClimbingStairs(int[] cost) {
        int dp[]= new int[cost.length];
        Arrays.fill(dp,-1);
        return Math.min(f(0,cost, dp), f(1, cost, dp));
    }
}
