class Solution {
    public int swimInWater(int[][] grid) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b)->{
                return a[0]-b[0];
            }
        );
        int m = grid.length, n = grid[0].length;
        int[][] vis = new int[m][n];

        //vis array contains threee states that is 0=in pq, 1= aleady visited, -1= not operated
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                vis[i][j] = -1;
            }
        }
        int ans=grid[0][0];

        pq.offer(new int[] {0, 0, 0});

        int[] ii= new int[]{0,1,0,-1};
        int[] jj= new int[]{1,0,-1,0};

        while (!pq.isEmpty()) {
            int[] temp = pq.poll();
            
            int dist = temp[0];
            int i = temp[1];
            int j = temp[2];

            ans= Math.max(ans, dist);
            if(i==m-1 && j==n-1){
                return ans;
            }

            vis[i][j]=1;

            for(int k=0;k<4;k++){
                int ni= ii[k]+i;
                int nj= jj[k]+j;

                if(ni>=0 && ni<=m-1 && nj>=0 && nj<=n-1 && vis[ni][nj]==-1){
                    pq.offer(new int[]{grid[ni][nj], ni,nj});
                    vis[ni][nj]=0;
                }
            }


        }

        return ans;    }
}
