class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>(n + 1);
        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        int[] dis = new int[n + 1];
        for (int i = 0; i < n + 1; i++) {
            adj.add(new ArrayList<>());
            dis[i] = (int) 1e8;
        }
        for (int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];
            adj.get(u).add(new int[] { v, wt });
        }
        q.offer(new int[] { k, 0 });
        dis[k] = 0;
        while (!q.isEmpty()) {
            int[] temp = q.poll();
            int curr = temp[0];
            for (int[] ed : adj.get(curr)) {
                int uu = ed[0];
                int wwt = ed[1];
                if (dis[uu] > dis[curr] + wwt && dis[curr] != (int) 1e8) {
                    dis[uu] = dis[curr] + wwt;
                    q.offer(new int[] { uu, dis[uu] });
                }

            }
        }
        int ans = 0;

        for (int i = 1; i < n + 1; i++) {

            if (dis[i] == (int) 1e8) {
                return -1;
            }

            ans = Math.max(ans, dis[i]);
        }

        return ans;
        
    }
}