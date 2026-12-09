class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int len = nums.length;
        int diff = Integer.MAX_VALUE;
        int res=0;
        Arrays.sort(nums);
        for(int i=0;i<len;i++){
            int left = i+1;
            int right = len -1;
            while(left<right){
                int sum = nums[i]+nums[left]+nums[right];
                if(diff>Math.abs(sum-target)){
                    res = sum;
                    diff = Math.abs(sum-target);
                }
                if(sum<target)
                    left++;
                else
                    right--;
            }
            
           

        }
        return res;
    }
}