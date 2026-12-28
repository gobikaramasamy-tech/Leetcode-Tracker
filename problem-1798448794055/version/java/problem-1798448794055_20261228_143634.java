// Last updated: 12/28/2026, 2:36:34 PM
1
2class Solution {
3    public boolean checkEqualPartitions(int[] nums, long target) {
4
5        long total = 1;
6
7        for (int num : nums) {
8            total *= num;
9        }
10
11        if (total != target * target) {
12            return false;
13        }
14
15        int n = nums.length;
16
17        for (int mask = 1; mask < (1 << n) - 1; mask++) {
18
19            long product = 1;
20
21            for (int i = 0; i < n; i++) {
22
23                if ((mask & (1 << i)) != 0) {
24                    product *= nums[i];
25
26                    if (product > target) {
27                        break;
28                    }
29                }
30            }
31
32            if (product == target) {
33                return true;
34            }
35        }
36
37        return false;
38    }
39}
40