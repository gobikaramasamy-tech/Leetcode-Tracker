// Last updated: 12/29/2026, 7:28:25 PM
1class Solution {
2    public int[] plusOne(int[] digits) {
3        int n= digits.length;
4        for(int i=n-1;i>=0;i--){
5            if(digits[i]<9){
6                digits[i]++;
7                return digits;
8            }
9            digits[i] = 0;
10
11        }
12        int[] result = new int[n+1];
13        result[0] = 1;
14        return result;
15    }
16}
17