class Solution {

    private void dfs(int[][] arr, int i, int j,int[][] heights){
        int m=heights.length;
        int n= heights[0].length;
        

        //work
        int[] ii={0,1,0,-1};
        int[] jj={1,0,-1,0};

        for(int k=0;k<4;k++){
            int ni= i+ii[k];
            int nj= j+jj[k];

            if(0<=ni && ni<m && 0<=nj && nj<n && arr[ni][nj]==0 && heights[ni][nj] >= heights[i][j]){
                arr[ni][nj]=1;
                dfs(arr,ni,nj,heights);
            }
        }

        //return
        return;
    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int m=heights.length;
        int n= heights[0].length;

        int p[][]=new int[m][n];
        int a[][]=new int[m][n];

        for(int i=0;i<n;i++){
            p[0][i]=1;
            a[m-1][i]=1;
        }
        for(int i=0;i<m;i++){
            p[i][0]=1;
            a[i][n-1]=1;
        }

        for(int i=0;i<n;i++){
            dfs(p,0,i,heights);
            dfs(a,m-1,i,heights);
        }
        for(int j=1;j<m;j++){
            dfs(p,j ,0,heights);
            dfs(a, j,n-1,heights);
        }
        List<List<Integer>> ans= new ArrayList<>();

        for(int r=0;r<m;r++){
            for(int c=0;c<n;c++){
                if(a[r][c]==1 && p[r][c]==1){
                    ans.add(new ArrayList<>(List.of(r,c)));
                }
            }
        }
        return ans;
    }
}
