class Solution {
    public int clumsy(int n) {
        Stack<Integer> st = new Stack<>();
        int op = 0;
        st.push(n);

        for(int i=n-1;i>=1;i--)
        {
            if(op%4 == 0){
                st.push(st.pop()*i);
            }
            else if(op%4 == 1){
                st.push(st.pop()/i);
            }
            else if(op%4 == 2){
                st.push(i);
            }
            else{
                st.push(-i);
            }
            op++;
        }
        int sum =0;
        while(!st.isEmpty()){
            sum+=st.pop();
        }
        return sum;
        
    }
}