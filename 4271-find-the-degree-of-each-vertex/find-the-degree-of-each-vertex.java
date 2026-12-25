class Solution {
    public int[] findDegrees(int[][] matrix) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i=0;i<matrix.length;i++){
            adj.add(new ArrayList<>());
        }
        int n = matrix.length;
        int m = matrix[0].length;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==1){
                    adj.get(i).add(j);
                }
            }
        }
        int[] ans = new int[n];

        for(int i=0;i<n;i++){
            int s = adj.get(i).size();
            ans[i]=s;
        }
        return ans;
    }
}