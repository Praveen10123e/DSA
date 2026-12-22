class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        if(n==1){
            return true;
        }
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] next : edges){
            int a = next[0];
            int b = next[1];

            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        Queue<Integer> q = new LinkedList<>();
        int[] vis = new int[n];

        q.offer(source);
        vis[source] = 1;
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(source);

        while(!q.isEmpty()){
            int curr = q.poll();
            for(int next : adj.get(curr)) {
                if(vis[next]==0){
                    ans.add(next);
                    q.offer(next);
                    vis[next] = 1;
                } 
            }       
        }
        return ans.contains(destination)?true:false;
        
    }
}