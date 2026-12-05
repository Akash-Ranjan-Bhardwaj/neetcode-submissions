class Solution {

    private void dfs(List<List<Integer>> adj,int i,int[] preq, boolean[] vis){
        vis[i]=true;
        for(int neigh: adj.get(i)){
            preq[neigh]--;
            if(preq[neigh]==0){
                dfs(adj, neigh, preq,vis);
            }
        }
        return ;
    }

    public boolean canFinish(int n, int[][] prerequisites) {
        //creating adj list and preq 
        List<List<Integer>> adj= new ArrayList<>();
        int[] preq= new int[n];

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[]  pair: prerequisites){
            adj.get(pair[1]).add(pair[0]);
            preq[pair[0]]++;
        }
        boolean[] vis= new boolean[n];

        //calling dfs for all starting nodes
        for(int i=0;i<n;i++){
            if(preq[i]==0 && vis[i]==false){
                dfs(adj,i,preq,vis);
            }
        }

        for(int i=0;i<n;i++){
            if(preq[i]>0){
                return false;
            }
        }
        return true;


    }
}
