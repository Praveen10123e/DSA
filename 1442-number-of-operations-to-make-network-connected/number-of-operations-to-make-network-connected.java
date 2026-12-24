class Solution {
    static int findParent(int node, int[] parent) {
        if (parent[node] == node) return node;

        return parent[node] = findParent(parent[node], parent);
    }

    static void union(int u, int v, int[] parent, int[] rank) {
        int pu = findParent(u, parent);
        int pv = findParent(v, parent);

        if (pu == pv) return;

        if (rank[pu] < rank[pv]) {
            parent[pu] = pv;
        }
        else if (rank[pu] > rank[pv]) {
            parent[pv] = pu;
        }
        else {
            parent[pv] = pu;
            rank[pu]++;
        }
    }

    public int makeConnected(int n, int[][] connections) {
        int[] parent = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        int extra = 0;
        int components = n;

        for (int[] edge : connections) {
            int pu = findParent(edge[0], parent);
            int pv = findParent(edge[1], parent);

            if (pu == pv) {
                extra++;
            }
            else {
                union(pu, pv, parent, rank);
                components--;
            }
        }

        int required = components - 1;

        if (extra >= required) {
            return required;
        }

        return -1;
    }
}