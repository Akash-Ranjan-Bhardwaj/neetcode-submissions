class Solution {

    private boolean dfs(int i,boolean[] vis,Set<Integer> path, List<List<Integer>> adj){
        //base case
        if(path.contains(i)){
            return false;
        }

        //work
        path.add(i);
        for(int neigh: adj.get(i)){
            if(!vis[neigh]){
                if(!dfs(neigh,vis,path,adj)){
                    return false;
                }
            }
        }
        vis[i]= true;

        return true;
    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        List<List<Integer>> adj= new ArrayList<>();

        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
            
        }
        boolean[] reachable= new boolean[numCourses];
        for(int[] pair: prerequisites){
            adj.get(pair[1]).add(pair[0]);
            reachable[pair[0]]=true;
        }

        Queue<Integer> q= new LinkedList<>();

        for(int i=0; i<numCourses ; i++){
            if (reachable[i]==false){
                q.offer(i);
            }
        }

        boolean[] vis= new boolean[numCourses];
        for(int i=0;i<numCourses;i++){
            vis[i]=false;
        }

        Set<Integer> path= new HashSet<>();

        while(!q.isEmpty()){
            if(!dfs(q.poll(),vis, path,adj)){
                return false;
            }
        }
        for(boolean flag:vis){
            if(!flag){
                return false;
            }
        }
        return true;
    }
}
