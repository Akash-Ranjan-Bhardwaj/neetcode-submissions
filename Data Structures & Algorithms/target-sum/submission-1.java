class Solution {
    int sum;

    private int fnx(int ind, int k, int[] nums, int[][] dp) {

        if (ind == nums.length) {
            return k == 0 ? 1 : 0;
        }

        // k can never be reached if it is outside [-sum, sum]
        if (k > sum || k < -sum) return 0;

        // shift k by sum so negative values map to valid indices
        if (dp[ind][k + sum] != -1) {
            return dp[ind][k + sum];
        }

        int pos = fnx(ind + 1, k - nums[ind], nums, dp);
        int neg = fnx(ind + 1, k + nums[ind], nums, dp);

        return dp[ind][k + sum] = pos + neg;
    }

    public int findTargetSumWays(int[] nums, int target) {

        sum = 0;
        for (int x : nums) {
            sum += Math.abs(x);
        }

        int n = nums.length;
        int[][] dp = new int[n][2 * sum + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return fnx(0, target, nums, dp);
    }
}