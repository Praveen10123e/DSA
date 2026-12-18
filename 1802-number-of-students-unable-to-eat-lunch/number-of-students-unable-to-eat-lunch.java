class Solution {
    public int countStudents(int[] arr, int[] arr1) {
        Queue<Integer> q = new ArrayDeque<>();

        Stack<Integer> st = new Stack<>();
        int count = 0;
        
         for(int i=arr1.length-1;i>=0;i--)
        {
            st.push(arr1[i]);
        }

        for(int i=0;i<arr1.length;i++)
        {
            q.add(arr[i]);
        }
        while(!q.isEmpty())
        {
            int r = q.poll();
            count++;
            if(!st.isEmpty() && r == st.peek()){
                st.pop();
                count = 0;
            }
            else if(st.isEmpty()){
               
            }
            else{
                q.add(r);
            }
            if(count == q.size()){
                return q.size();
            }
        }
        return q.size();

        
    }
}