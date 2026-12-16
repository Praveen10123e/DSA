class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        HashMap<Integer,Integer> map = new HashMap<>();

        Stack<Integer> st = new Stack<>();

        for(int i = n2-1;i>=0;i--){
            while(!st.isEmpty() && nums2[i]>st.peek() ){
                    st.pop();
            }
            
                if(st.isEmpty()){
                    map.put(nums2[i],-1);

                    st.push(nums2[i]);

                }
                else if(nums2[i]<st.peek())
                {
                    map.put(nums2[i],st.peek());
                    st.push(nums2[i]);
                }
            
        }
        for(int i=0;i<n1;i++){
            nums1[i] = map.get(nums1[i]);
        }
        System.out.println(map);
        return nums1;
    }
}