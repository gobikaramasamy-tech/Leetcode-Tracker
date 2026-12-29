// Last updated: 12/29/2026, 7:30:15 PM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int max = 0;
4        int count = 0;
5        for (int num : nums) {
6            if (num != 1) {
7                count = 0;
8            } else {
9                count++;
10            }
11            
12            max = Math.max(max, count);
13        }
14        
15        return max;
16    }
17}