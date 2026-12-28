// Last updated: 12/28/2026, 1:49:52 PM
1
2class Solution {
3    public int arraySign(int[] nums) {
4
5        int count = 0;
6
7        for (int i = 0; i < nums.length; i++) {
8
9            if (nums[i] == 0) {
10                return 0;
11            }
12
13            if (nums[i] < 0) {
14                count++;
15            }
16        }
17
18        if (count % 2 == 0) {
19            return 1;
20        } else {
21            return -1;
22        }
23    }
24}
25