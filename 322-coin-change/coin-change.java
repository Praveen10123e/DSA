// class Solution {
//     static void solve(int ind , int[] arr,int target ,List<List<Integer>> lt,List<Integer> cur)
//     {
//         if(target == 0 || ind  == arr.length){
//             if(target==0){
//             lt.add(new ArrayList<>(cur));
//             return;
//             }
//             return;
//         }
//         if(arr[ind]<=target){
//             cur.add(arr[ind]);

//             solve(ind,arr,target-arr[ind],lt,cur);
//             cur.remove(cur.size()-1);
//         }
//         solve(ind+1,arr,target,lt,cur);

       
//     }
//     public int coinChange(int[] arr, int amount) {
//         List<List<Integer>> lt = new ArrayList<>();
//         List<Integer> cur = new ArrayList<>();
//         solve(0,arr,amount,lt,cur);
//         int ans = Integer.MAX_VALUE;
//         for(int i=0;i<lt.size();i++)
//         {
//             ans = Math.min(ans,lt.get(i).size());
//         }        System.out.println(lt);

//         return ans == Integer.MAX_VALUE?-1:ans;
//         // return ans;

//     }
// }



class Solution {
    static int ans;

    static void solve(int ind, int[] arr, int target,
                      int count, int[][] dp) {

        if (target == 0) {
            ans = Math.min(ans, count);
            return;
        }

        if (ind == arr.length)
            return;

        if (dp[ind][target] <= count)
            return;

        dp[ind][target] = count;

        if (arr[ind] <= target) {
            solve(ind, arr, target - arr[ind], count + 1, dp);
        }

        solve(ind + 1, arr, target, count, dp);
    }

    public int coinChange(int[] arr, int amount) {

        ans = Integer.MAX_VALUE;

        int[][] dp = new int[arr.length][amount + 1];

        for (int[] row : dp) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        solve(0, arr, amount, 0, dp);

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}