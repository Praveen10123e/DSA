class Solution {
    public int countPaths(int n, int[][] roads) {

        List<List<int[]>> adj = new ArrayList<>(n);

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : roads){
            int a = edge[0];
            int b = edge[1];
            int wt = edge[2];

            adj.get(a).add(new int[]{b,wt});
            adj.get(b).add(new int[]{a,wt});
        }

        PriorityQueue<long[]> q = new PriorityQueue<>(
            (a,b) -> Long.compare(a[1],b[1])
        );

        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);

        int[] ways = new int[n];

        q.add(new long[]{0,0});
        dist[0] = 0;
        ways[0] = 1;

        while(!q.isEmpty()){

            long[] temp = q.poll();
            int u = (int)temp[0];

            if(temp[1] > dist[u]){
                continue;
            }

            for(int[] ed : adj.get(u)){

                int v = ed[0];
                int wwt = ed[1];

                if(dist[v] > dist[u] + wwt){

                    dist[v] = dist[u] + wwt;
                    ways[v] = ways[u];

                    q.add(new long[]{v,dist[v]});
                }
                else if(dist[v] == dist[u] + wwt){

                    ways[v] = (ways[v] + ways[u]) % 1000000007;
                }
            }
        }

        return ways[n-1];
    }
}