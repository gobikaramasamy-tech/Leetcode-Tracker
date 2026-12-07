// Last updated: 12/7/2026, 11:14:08 AM
1class Solution {
2    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
3
4        if (nums1.length > nums2.length) {
5            return findMedianSortedArrays(nums2, nums1);
6        }
7
8        int m = nums1.length;
9        int n = nums2.length;
10
11        int low = 0, high = m;
12
13        while (low <= high) {
14
15            int cut1 = (low + high) / 2;
16            int cut2 = (m + n + 1) / 2 - cut1;
17
18            int left1 = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1];
19            int left2 = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1];
20
21            int right1 = (cut1 == m) ? Integer.MAX_VALUE : nums1[cut1];
22            int right2 = (cut2 == n) ? Integer.MAX_VALUE : nums2[cut2];
23
24            if (left1 <= right2 && left2 <= right1) {
25
26                if ((m + n) % 2 == 0) {
27                    return ((double)Math.max(left1, left2)
28                          + Math.min(right1, right2)) / 2;
29                }
30
31                return Math.max(left1, left2);
32            }
33
34            else if (left1 > right2) {
35                high = cut1 - 1;
36            }
37
38            else {
39                low = cut1 + 1;
40            }
41        }
42
43        return 0.0;
44    }
45}