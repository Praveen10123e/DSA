class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for(int i=0;i<tokens.length;i++)
        {
            if (!tokens[i].equals("+") && !tokens[i].equals("-") && !tokens[i].equals("*") && !tokens[i].equals("/")){
                st.push(Integer.parseInt(tokens[i]));
            }
            else{
                String ch = tokens[i];
                if(ch.equals("+")){
                    int a = st.pop();
                    int b = st.pop();
                    st.push(b+a);
                }
                else if(ch.equals("-")){
                    int a = st.pop();
                    int b = st.pop();
                    st.push(b-a);
                }
                else if(ch.equals("*")){
                    int a = st.pop();
                    int b = st.pop();
                    st.push(b*a);
                }
                else if(ch.equals("/")){
                    int a = st.pop();
                    int b = st.pop();
                    st.push(b/a);
                }
            }
        }
        return st.pop();

    }
}