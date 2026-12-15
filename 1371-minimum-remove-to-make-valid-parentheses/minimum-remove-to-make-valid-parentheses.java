class Solution {
    public String minRemoveToMakeValid(String s) {
        Stack<Integer> st = new Stack<>();

        int[] valid = new int[s.length()];
        int n = s.length();

        for(int i=0;i<n;i++)
        {
            char ch = s.charAt(i);
            if(ch == '('){
                st.push(i);
            }
            else{
                if(!st.isEmpty() && (ch == ')' && s.charAt(st.peek()) == '(')){
                    
                    valid[st.pop()] = 1;
                    valid[i] = 1;
                }
                else if(st.isEmpty() && ch == ')')
                {
                    valid[i]=0;
                }
                else{
                    valid[i]=1;
                }
            }

        }
        while(!st.isEmpty()){
            int ind = st.pop();
            valid[ind] = 0;
        }
        StringBuilder str = new StringBuilder();
        for(int i=0;i<valid.length;i++){
            if(valid[i]==1){
                str.append(s.charAt(i));
            }
            
        }
        return str.toString();
        
    }
}