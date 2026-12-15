class Solution {
    public int minOperations(String[] logs) {
        Stack<Integer> st = new Stack<>();
        int i=0;
        int count=0;
        for(String s: logs){
            if(s.equals("../")){
                if(!st.isEmpty())
                    st.pop();
            }
            else if(s.equals("./")){
                continue;
            }
            else
            {
                st.push(i);
                i++;
            }
        }
        while(!st.isEmpty()){
            count++;
            st.pop();
        }
        return count;
        
    }
}