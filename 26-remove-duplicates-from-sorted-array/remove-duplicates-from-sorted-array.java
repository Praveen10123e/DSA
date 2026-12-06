// class Solution {
//     public int removeDuplicates(int[] nums) {
//         Set<Integer> set = new HashSet<>();
//         for (int num : nums) {
//             set.add(num);
//         }
//         return set.size();
        
//     }
// }
class Solution {
    public int removeDuplicates(int[] nums) {
        int l  = nums.length;

        if(l == 0){
            return 0;
        }
        int j=0;
        for(int i = 1 ;i<l;i++){
            if(nums[i]!=nums[j]){
                j++;
                nums[j]=nums[i];
            }
        }
        return j+1;
    }
}