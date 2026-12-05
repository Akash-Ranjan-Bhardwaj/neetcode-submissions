class Solution {
    public int maxProfit(int[] prices) {

        int n = prices.length;

        int itr = n - 2;
        int largest = prices[n - 1];

        int ans = 0;

        while (itr >= 0) {

            int curr = prices[itr];

            if (curr >= largest) {
                largest = curr;
            } else {
                int profit = largest - curr;
                ans = Math.max(profit, ans);
            }

            itr--;   // missing line
        }

        return ans;
    }
}