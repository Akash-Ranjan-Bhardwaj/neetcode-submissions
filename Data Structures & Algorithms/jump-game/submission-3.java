class Solution {
    public boolean canJump(int[] nums) {
        //mi:: maximum index
        int mi=0;
        for(int i=0;i<nums.length;i++){
            if(i>mi) return false;
            mi= Math.max(mi, i+nums[i]);

            if(mi>= nums.length-1) return true;
        }
        return false;
    }
}
