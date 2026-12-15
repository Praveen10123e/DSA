class Solution {
    public String makeGood(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder str = new StringBuilder();
        int n = s.length();

        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(!st.isEmpty() && ((Character.isLowerCase(ch) && st.peek()==Character.toUpperCase(ch)) || (Character.isUpperCase(ch) && st.peek()==Character.toLowerCase(ch)))){
                st.pop();
            }
            else{
                st.push(ch);
            }
        //     if(Character.isLowerCase(ch)){
        //         st.push(ch);
        //     }
        //     else{
        //         if(!st.isEmpty()){
        //             st.pop();
        //         }
        //         else if(st.isEmpty()){
        //             continue;
        //         }
        //     }
        }
        return st.toString().replace("[","").replace("]","").replace(", ","");
        
    }
}