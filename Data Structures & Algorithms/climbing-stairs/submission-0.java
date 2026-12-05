class Solution {

    private int fnx(int n,int dp[]){
        if(dp[n]!=-1){
            return dp[n];
        }
        

        int left= fnx(n-1,dp);
        int right= fnx(n-2,dp);

        return dp[n]=left+right;
    }

    public int climbStairs (int n) {
        int dp[]= new int[n+1];
        for(int i=0;i<n+1;i++){
            dp[i]=-1;
        }
        dp[0]=1;
        dp[1]=1;
        return fnx(n,dp);

    }
}
