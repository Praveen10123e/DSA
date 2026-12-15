class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        int n = operations.length;
        int sum =0;

        for(int i=0;i<n;i++){
            String ch = operations[i];
            
            if(ch.equals("+")){
                int a = st.pop();
                int b = st.peek();
                int s = a+b ;
                st.push(a);
                st.push(s);

            }
            else if(ch.equals("D")){
                int a = st.peek();
                int d = a*2;
                st.push(d);
            }
            else if(ch.equals("C")){
                st.pop();
            }
            else{
                st.push(Integer.parseInt(ch));
            }

            
        }    
        while(!st.isEmpty()){
            sum+=st.pop();
        }
        return sum;

    }
}