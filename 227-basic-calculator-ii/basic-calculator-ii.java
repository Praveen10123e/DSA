class Solution {
    public int calculate(String s) {
        Stack<Integer> st = new Stack<>();

        int num = 0;
        char prevOp = '+';

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }

            if ((!Character.isDigit(ch) && ch != ' ') ||
                i == s.length() - 1) {

                if (prevOp == '+') {
                    st.push(num);
                }
                else if (prevOp == '-') {
                    st.push(-num);
                }
                else if (prevOp == '*') {
                    st.push(st.pop() * num);
                }
                else if (prevOp == '/') {
                    st.push(st.pop() / num);
                }

                prevOp = ch;
                num = 0;
            }
        }

        int ans = 0;

        while (!st.isEmpty()) {
            ans += st.pop();
        }

        return ans;
    }
}