class Solution {

    private int fnx(int i, int j,int[][] dp, String s){
        if(i>j) return 0;

        if(dp[i][j]!=-2) return dp[i][j];

        if(s.charAt(i)!=s.charAt(j)){
            return dp[i][j]=-1;
        }
        int len= fnx(i+1,j-1,dp,s);

        if(len==-1){
            return dp[i][j]=-1;
        }
        return dp[i][j]= 2+len;
    }

    public String longestPalindrome(String s) {

        int n= s.length();

        int[][] dp= new int[n][n];
        for (int[] row : dp) {
            Arrays.fill(row, -2);
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                if(i==j){
                    dp[i][j]=1;
                    continue;
                }
                dp[i][j]=0;
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                 fnx(i,j,dp,s);
            }
        }   
        int x=-1;
        int y=-1;
        int ans =-1;

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(dp[i][j]> ans){
                    ans=dp[i][j];
                    x=i;
                    y=j;
                }
            }
        }
        return s.substring(x,y+1);
    }
}
