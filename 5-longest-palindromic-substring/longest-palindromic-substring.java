class Solution {
    static int maxlen = 0;
    static int start = 0;
    public void expand(String s,int l,int r){
        while(l>=0&&r<s.length() && s.charAt(l)==s.charAt(r)){
            int len = r-l+1;
            if(maxlen<len){
                maxlen = len;
                start=l;
            }
            l--;
            r++;
        }
    }
    public String longestPalindrome(String s) {
        maxlen = 0;
        start = 0;
        
        for(int i=0;i<s.length();i++)
        {
            expand(s,i,i);
            expand(s,i,i+1);
        }
        return s.substring(start,start+maxlen);


        
    }
}