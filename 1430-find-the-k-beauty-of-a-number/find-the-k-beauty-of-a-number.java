class Solution {
    public int divisorSubstrings(int num, int k) {
        int n = 0;
        n = (int) Math.log10(num)+1;
        int arr [] = new int[n];
        int num1=num;
        for(int i = n-1; i>=0; i--){
            int d = num1%10;
            arr[i] = d;
            num1 = num1 /  10;

        }
        int left = 0;
        int right = 0;
        int num2 = 0;
        
        int count = 0;
        while(right<arr.length){
            num2 = num2 * 10 + arr[right];
            if(right-left+1 == k){
               
                if(num2 !=0 &&num%num2==0){
                    count++;
                    num2%=(int) Math.pow(10,k-1);
                    left++;
                }
                else{
                    num2%=(int) Math.pow(10,k-1);
                    left++;
                }
            }
         
         
         
         right++;
        }
        
        return count;
    
        
        
    }
}