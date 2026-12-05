class Solution {
    int[] nums;
    int ans=-1;
    int n;

    private void f(int l, int r, int jumps){
        if(r<l){
            return;
        }
        if(r>= n-1){
            ans= jumps;
            return;
        }
        int maxReach= r;
        for(int i=l;i<=r;i++){
            maxReach= Math.max(i+nums[i], maxReach);
        }
        f(r+1, maxReach, jumps+1);
        return;
    }

    public int jump(int[] nums) {
        this.nums=nums;
        this.n= nums.length;
        f(0,0,0);
        return ans;
    }
}
