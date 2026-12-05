class Solution {
    public int maxSubArray(int[] nums) {
        int cs=0;
        int ans= nums[0];

        for(int x: nums){
            cs+=x;

            ans= Math.max(ans,cs);

            if(cs<0) cs=0;
        }

        return ans;
    }
}
