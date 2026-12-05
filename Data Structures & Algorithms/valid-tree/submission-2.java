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
    public boolean validTree(int n, int[][] edges) {

        if(n-1!= edges.length) return false;
        DSU dsu = new DSU(n);

        for (int[] pair : edges) {
            int a = pair[0];
            int b = pair[1];

            int aa = dsu.find(a);
            int bb = dsu.find(b);

            if (aa == bb) {
                return false;
            }
            dsu.union(aa, bb);
        }

        return true;
    }
}
