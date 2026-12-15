class Solution {
    public String removeDuplicates(String s, int k) {
        Stack<Character> st = new Stack<>();
        Stack<Integer> freq = new Stack<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!st.isEmpty() && st.peek() == ch) {

                int count = freq.pop() + 1;

                if (count == k) {
                    st.pop();
                }
                else {
                    freq.push(count);
                }
            }
            else {
                st.push(ch);
                freq.push(1);
            }
        }

        for (int i = 0; i < st.size(); i++) {
            char ch = st.get(i);
            int count = freq.get(i);

            for (int j = 0; j < count; j++) {
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}