class Solution {

    private int[] dp;

    private int fnx(int ind, int[] nums, int n){
        if(ind>= n-1){
            return 1;
        }
        if(dp[ind]!=-1) return dp[ind];

        for(int i=nums[ind];i>=1;i--){
            if(fnx(ind+i, nums, n)==1){
                return dp[ind]=1;
            }
        }
        return dp[ind]=0;
    }


    public boolean canJump(int[] nums) {
        dp= new int[nums.length];
        
        Arrays.fill(dp,-1);
        dp[nums.length-1]=1;
        fnx(0,nums,nums.length);
        return dp[0]==1;
    }
}
