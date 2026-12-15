class Solution {
    public String removeStars(String s) {
        Stack<Character> st = new Stack<>();
        int l = s.length();

        for(int i=0;i<l;i++)
        {
            char ch = s.charAt(i);
            if(s.charAt(i)!='*'){
                st.push(ch);
            }
            else if(s.charAt(i)=='*'){
                st.pop();
            }
        }
        StringBuilder str = new StringBuilder();
        while(!st.empty())
        {
            str.append(st.pop());
        }
        
        return str.reverse().toString();
    }
}