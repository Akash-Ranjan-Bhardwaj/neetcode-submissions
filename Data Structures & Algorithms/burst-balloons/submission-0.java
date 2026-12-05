class Solution {
    private int f(int i, int j, int[] nums, int[][] dp) {
        // base case
        if(dp[i+1][j+1]!=-1){
            return dp[i+1][j+1];
        }
        if (i + 1 == j)
            return dp[i+1][j+1]= 0;
        // work

        int maxi = -(int) 1e9;
        int a, b;
        if (i == -1) {
            a = 1;
        } else {
            a = nums[i];
        }
        if (j == nums.length) {
            b = 1;
        } else {
            b = nums[j];
        }
        for (int k = i + 1; k <= j - 1; k++) {
            maxi = Math.max(maxi, f(i, k, nums,dp) + f(k, j, nums,dp) + (a * nums[k] * b));
        }

        // return
        return dp[i+1][j+1]=maxi;
    }

    public int maxCoins(int[] nums) {
        int[][] dp= new int[nums.length+2][nums.length+2];
        for(int[] row: dp){
            Arrays.fill(row,-1);
        }
        return f(-1, nums.length, nums,dp);
    }
}
