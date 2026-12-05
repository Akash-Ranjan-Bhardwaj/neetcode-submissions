class Solution {

    private int fnx(int ind,int amount, int[] coins){
        if(amount==0) return 0;
        if(ind== coins.length) return (int)1e9;

        int take=(int)1e9;
        if(amount>= coins[ind]){
            take= fnx(ind, amount-coins[ind], coins);
        }
        int notTake= fnx(ind+1, amount, coins);

        if(take >= (int)1e9 && notTake>=(int)1e9){
            return (int)1e9;
        }
        return Math.min(take+1, notTake);
     }

    public int coinChange(int[] coins, int amount) {
        int ans= fnx(0, amount, coins);
        if(ans>= (int)1e9) return -1;

        return ans;
    }
}
