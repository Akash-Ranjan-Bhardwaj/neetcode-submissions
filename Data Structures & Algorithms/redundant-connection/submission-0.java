class DSU {
    int[] parent;
    int[] size;

    DSU(int n) {
        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    void union(int a, int b) {
        int aa = find(a);
        int bb = find(b);

        if (size[bb] > size[aa]) {
            int t = aa;
            aa = bb;
            bb = t;
        }

        parent[bb] = aa;
        size[aa] += size[bb];
    }

    int find(int node) {
        if (parent[node] == node) {
            return node;
        }

        return parent[node] = find(parent[node]);
    }
}
class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        DSU dsu= new DSU(edges.length+1);

        for(int[] p: edges){
            int a=p[0];
            int b=p[1];

            int aa= dsu.find(a);
            int bb= dsu.find(b);

            if(aa==bb){
                return p;
            }
            dsu.union(aa,bb);
            
        }


        return new int[0];














    }
}
