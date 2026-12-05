class Solution {
    private int f(int ind, int[] nums,int[] dp) {
        if (ind >= nums.length)
            return 0;
        if (dp[ind] != -1)
            return dp[ind];

        int op1 = f(ind + 1, nums, dp) + 0;
        int op2 = f(ind + 2, nums, dp) + nums[ind];

        return dp[ind] = Math.max(op1, op2);
    }

    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return f(0, nums,dp);
    }
}
