class Solution {

    private void dfs(List<List<Integer>> adj,int i,int[] preq){
        
        for(int neigh: adj.get(i)){
            preq[neigh]--;
            if(preq[neigh]==0){
                dfs(adj, neigh, preq);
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
        Queue<Integer> q= new LinkedList<>();
        for(int i=0;i<n;i++){
            if(preq[i]==0){
                q.offer(i);
            }
        }

        //calling dfs for all starting nodes
        while(!q.isEmpty()){
            dfs(adj,q.poll(),preq);
        }

        for(int i=0;i<n;i++){
            if(preq[i]>0){
                return false;
            }
        }
        return true;


    }
}
