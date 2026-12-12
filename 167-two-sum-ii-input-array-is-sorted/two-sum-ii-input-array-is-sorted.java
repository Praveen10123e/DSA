class Solution {
    public int[] twoSum(int[] nums, int target) {
        //  int sum;
        //  for(int i=0;i<nums.length;i++)
        //  {
        //      sum=0;
        //      for(int j=i+1;j<nums.length;j++)
        //      {
        //          if(nums[i]+nums[j]==target)
        //          {
        //              return new int[]{i+1,j+1};
        //          }
        //      }
        //  }
        //  return new int[]{};
        int l = nums.length;

        int left = 0;
        int right = l-1;
        while(left<right){
            int sum = nums[left]+nums[right];
            if(sum == target){
                return new int[]{left+1,right+1};
                
            }
            else if(sum<target){
                left++;
            }
            else{
                right--;
            }
        }
            return new int[]{};        
    }
    
}