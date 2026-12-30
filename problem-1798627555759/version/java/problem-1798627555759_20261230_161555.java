// Last updated: 12/30/2026, 4:15:55 PM
1class Solution {
2    public int singleNumber(int[] nums) {
3
4        int result = 0;
5
6        for(int i = 0; i < nums.length; i++) {
7            result = result ^ nums[i];
8        }
9
10        return result;
11    }
12}