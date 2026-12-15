class Solution {
    public String removeStars(String s) {
        Stack<Character> st = new Stack<>();
        int l = s.length();
        String sp="";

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
        while(!st.empty())
        {
            sp+=st.pop();
        }
        String rev = new StringBuilder(sp).reverse().toString();
        return rev;
    }
}