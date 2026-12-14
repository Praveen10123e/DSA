class Solution {
    public boolean ans(int a , int n, int m)
    {
        if(n <=0 || Math.pow(3,a) > n)
            return false;
        if(Math.pow(3,a)== n)
            return true;
        return ans(a+1 , n , m);
    }
    public boolean isPowerOfThree(int n) {
        return ans(0,n,n);        
    }
}