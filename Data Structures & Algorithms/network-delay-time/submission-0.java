class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        // creating adj list
        List<List<List<Integer>>> adj = new ArrayList<>();
        for (int i = 0; i < n + 1; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] t : times) {
            adj.get(t[0]).add(new ArrayList(List.of(t[1], t[2])));
        }

        PriorityQueue<List<Integer>> minHeap = new PriorityQueue<>((a, b) -> a.get(0) - b.get(0));
        minHeap.offer(new ArrayList<>(List.of(0, k)));
        boolean[] vis = new boolean[n + 1];
        int count = 0;
        int ans = 0;

        while (!minHeap.isEmpty()) {
            List<Integer> p = minHeap.poll();

            int dist = p.get(0);
            int node = p.get(1);

            if (vis[node]) {
                continue;
            }

            count++;
            vis[node] = true;
            ans = dist;

            for (List<Integer> x : adj.get(node)) {
                minHeap.offer(new ArrayList(List.of(x.get(1) + dist, x.get(0))));
            }
        }
        if (count != n)
            return -1;

        return ans;
    }
}
