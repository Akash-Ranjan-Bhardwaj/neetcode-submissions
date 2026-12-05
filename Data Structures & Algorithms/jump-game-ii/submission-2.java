class Solution {
    public int jump(int[] nums) {
        int l=0,r=0;
        int n= nums.length;
        int jumps=0;

        while(r>=l && r< n-1){
            int maxReach= r;

            for(int i=l;i<=r;i++){
                maxReach= Math.max(maxReach, i+nums[i]);
            }

            l=r+1; r=maxReach; jumps+=1;
        }

        if(r<l){
            return -1;
        }
        return jumps;
    }
}
