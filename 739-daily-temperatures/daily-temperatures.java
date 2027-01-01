class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st = new Stack<>();
        int len = temperatures.length;
        int ans[] = new int[len];
        Arrays.fill(ans,0);

        for(int i=len-1; i>=0; i--){
            while(!st.isEmpty() && temperatures[st.peek()]<=temperatures[i]){
                st.pop();
            }
            if(!st.isEmpty() && temperatures[st.peek()]>temperatures[i]){
                ans[i] = st.peek() - i;
            }
                st.push(i);
        }
        return ans;
    }
}