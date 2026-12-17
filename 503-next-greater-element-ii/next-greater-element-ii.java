class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n= nums.length;
        // int[] newarr = new int[n*2];
        // int[] newarr1 = new int[n*2];
        // for(int i=0; i<n;i++)
        // {
        //     newarr[i]=nums[i];
        //     newarr[n+i]=nums[i];
        // }
        // int n1 = newarr.length;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[n];
        // for(int i=0;i<n;i++)
        // {
        //     ans[i]=-1;
        //     for(int j=i+1;j<i+n;j++)
        //     {
        //         if(newarr[j]>nums[i])
        //         {
        //         ans[i]=newarr[j];
        //         break;

        //         }
                
        //     }
        // }
        // return ans;

        for(int i=2*n-1;i>=0;i--)
        {
            int curr = nums[i%n];
            while(!st.isEmpty() && curr>=st.peek()){
                st.pop();
            }
            if(i<n){
                if(st.isEmpty()){
                    ans[i]=-1;
                }
            
                else{
                    ans[i]=st.peek();
                }
            }
            st.push(curr);
        }
        // for(int i=0;i<n;i++){
        //     ans[i] = newarr1[i];
        // }
        
        return ans;
    }
}