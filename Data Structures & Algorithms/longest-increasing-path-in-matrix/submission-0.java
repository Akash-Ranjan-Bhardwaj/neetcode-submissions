class Solution {

    private int fnx(int  i, int j,int[][] matrix, int[][] dp){
        
        if(dp[i][j]!=-1){
            return dp[i][j];
        }

        int m=matrix.length, n= matrix[0].length;

        int[] ii= new int[]{0,1,0,-1};
        int[] jj= new int[]{1,0,-1,0};

        
        int maxLen=0;
        for(int k=0;k<4;k++){
            int ni= ii[k]+i;
            int nj= jj[k]+j;

            if(ni>=0 && ni<=m-1 && nj>=0 && nj<=n-1 && matrix[ni][nj]> matrix[i][j]){
                maxLen= Math.max(fnx(ni,nj,matrix,dp),maxLen);
            }
        }
        return dp[i][j]=1+maxLen;
    }

    public int longestIncreasingPath(int[][] matrix) {
        int m=matrix.length, n= matrix[0].length;

        int[][] dp = new int[m][n];
        for(int[] row: dp){
            Arrays.fill(row,-1);
        }

        int ans=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                ans= Math.max(fnx(i,j,matrix,dp), ans );
            }
        }
        return ans;
    }
}
