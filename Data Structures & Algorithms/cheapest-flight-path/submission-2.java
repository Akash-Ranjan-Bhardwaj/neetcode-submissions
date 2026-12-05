class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        //ceating adj list
        List<List<int[]>> adj= new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] p: flights){
            adj.get(p[0]).add(new int[]{p[1],p[2]});
        }

        //creating pq
        PriorityQueue<int[]> pq= new PriorityQueue<>((a,b)->{
            return Integer.compare(a[0],b[0]);
        });

        pq.offer(new int[]{0,src,0});

        int[][] vis= new int[n][2];
        for(int i=0;i<n;i++){
            vis[i]=new int[]{(int) 1e9,(int) 1e9};
        }
        vis[src]=new int[]{0,0};

        while(!pq.isEmpty()){
            int[] temp= pq.poll();
            int currCost= temp[0];
            int node= temp[1];
            int currStop= temp[2];

            if(dst==node){
                return currCost;
            }
            if(currStop>k){
                continue;
            }

            for(int[] t: adj.get(node)){
                int neigh=t[0];
                int ew= t[1];

                if(currCost+ew < vis[neigh][0] || currStop+1<=vis[neigh][1]){
                    vis[neigh][0]= currCost+ew;
                    vis[neigh][1]=currStop+1;
                    pq.offer(new int[]{currCost+ew, neigh, currStop+1});
                }
                
            }
        }

        return -1;

    }
}
