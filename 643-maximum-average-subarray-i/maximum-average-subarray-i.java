class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum=0;
        for(int i =0;i<k;i++)
        {
            sum=sum+nums[i];

        }
        int maxsum=sum;
        for(int i=k;i<nums.length;i++)
        {
            sum=sum-nums[i-k];
            sum=sum+nums[i];
            maxsum=Math.max(maxsum,sum);
        }
        return (double)maxsum/k;
    }
}

// class Solution {
//     public double findMaxAverage(int[] nums, int k) {
//         int l = nums.length;
//         int csum,max=Integer.MIN_VALUE;
//         for(int i=0;i<=l-k;i++)
//         {
//             csum=nums[i];
//             for(int j=i+1;j<k+i;j++){
//                 csum+=nums[j];
//                 System.out.println(csum);
                

               
//             } 
//             System.out.println(csum);
//             max = Math.max(csum,max);
//         }
//         return (double)max/k;
//     }
// }