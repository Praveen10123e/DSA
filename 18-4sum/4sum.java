class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);
        int len = nums.length;
        long sum=0;

        for(int i=0;i<len-3;i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            for(int j=i+1;j<len-2;j++){
                if(j>i+1 && nums[j] == nums[j-1]){
                    continue;
                }
                int left = j+1;
                int right = len-1;
                while(left<right){

                     sum = (long)nums[i] + nums[j] + nums[left] + nums[right];

                    if(sum == target){
                        result.add(Arrays.asList(nums[i],nums[j],nums[left],nums[right]));    
                        left++;
                        right--;
                        while(left<right && nums[left] == nums[left-1]){
                            left++;
                        }
                        while(left<right && nums[right] == nums[right+1]){
                            right--;
                        }
                    }
                   
                    else if(sum<target){
                        left++;
                    }
                    else if(sum>target){
                        right--;
                    } 
                    
                    
                }
               
                
            }
        }
         return result;

    }
}