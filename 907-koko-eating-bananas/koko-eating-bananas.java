class Solution {
    static boolean check(int mid , int[] arr , int  k){
        long p =0;
        for(int i=0;i<arr.length;i++)
        {
           p += (long) Math.ceil((double)arr[i]/mid);
            
        }
        if(p<=k){
            return true;
        }
        return false;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int n =piles.length;
        int low = 1;
        int max =0;
        for(int i=0;i<n;i++){
            max = Math.max(max,piles[i]);
        }
        int high = max;

        while(low<high){
            int mid = low +(high-low)/2;
            if(check(mid,piles,h)){
                high = mid ;
            }
            else{
                low = mid + 1;
                 

            }
        }
            return low;

    }
}