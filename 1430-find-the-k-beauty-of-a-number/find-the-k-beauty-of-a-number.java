
class Solution {
    public int divisorSubstrings(int num, int k) {

        int count = 0;
        int window = 0;

        int temp = num;
        int digits = (int)Math.log10(num) + 1;

        int[] arr = new int[digits];

        for(int i = digits - 1; i >= 0; i--) {
            arr[i] = temp % 10;
            temp /= 10;
        }

        int left = 0;

        for(int right = 0; right < digits; right++) {

            window = window * 10 + arr[right];

            if(right - left + 1 == k) {

                if(window != 0 && num % window == 0) {
                    count++;
                }

                window %= (int)Math.pow(10, k - 1);
                left++;
            }
        }

        return count;
    }
}
