// class Solution {
//     public int maxVowels(String s, int k) {
//         int count=0;
//         int max=0;
//         for(int i=0;i<k;i++)
//         {
//             char ch = s.charAt(i);
//             if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
//             {
//                 count++;
//             }
//         }
//         max=count;
//         for(int i=k;i<s.length();i++)
//         {
//             char add = s.charAt(i);
//             char rem = s.charAt(i-k);
//             if(add=='a'||add=='e'||add=='i'||add=='o'||add=='u')
//             {
//                 count++;
//             }
//             if(rem=='a'||rem=='e'||rem=='i'||rem=='o'||rem=='u')
//             {
//                 count--;
//             }
//             max=Math.max(max,count);

//         }
//         return max;
//     }
// }


class Solution {
    int isvowel(char c){
        if(c =='a'||c=='e'||c=='i'||c=='o'||c=='u'){
            return 1;
        }
        return 0;
    }
    public int maxVowels(String s, int k) {
        int count =0;int max = Integer.MIN_VALUE;
        int right=0,left=0;
        for(int i=0;i<k;i++)
        {
            if(isvowel(s.charAt(i))==1){
                count++;
            }
        }

        max=count;
        System.out.println(max);
        for(right=k;right<s.length();right++)
        {
            if(isvowel(s.charAt(left++))==1){
                count--;
            }
            if(isvowel(s.charAt(right))==1){
                count++;
            }
            max=Math.max(max,count);
            System.out.println(max);

        }
        
        

        return max;
    }
}