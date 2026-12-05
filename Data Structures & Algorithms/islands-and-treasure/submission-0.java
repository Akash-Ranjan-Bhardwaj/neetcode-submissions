class Solution {
    public void islandsAndTreasure(int[][] grid) {
        
        int m=grid.length;
        int n= grid[0].length;
        Queue<List<Integer>> q = new LinkedList<>(); 

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0){
                    q.offer(new ArrayList<>(List.of(i,j,0)));
                }
            }
        }

        while(!q.isEmpty()){
            List<Integer> al= q.poll();
            int i=al.get(0);
            int j=al.get(1);
            int level= al.get(2);

            int[] ii={1,0,-1,0};
            int[] jj={0,-1,0,1};

            for(int k=0;k<4;k++){
                int ni= i+ii[k];
                int nj= j+jj[k];

                if(0<=ni&& ni<=m-1 && 0<=nj && nj<=n-1 && (grid[ni][nj]>level+1 ) ){
                    grid[ni][nj]=level+1;
                    q.offer(new ArrayList<>(List.of(ni,nj,level+1)));
                }
            }
        }

        return;

    }
}
