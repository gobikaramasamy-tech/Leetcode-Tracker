// Last updated: 12/30/2026, 12:37:46 PM
1class Solution {
2    public List<List<Integer>> generate(int numRows) {
3
4        List<List<Integer>> result = new ArrayList<>();
5
6        for(int i = 0; i < numRows; i++) {
7
8            List<Integer> row = new ArrayList<>();
9
10            for(int j = 0; j <= i; j++) {
11
12                if(j == 0 || j == i) {
13                    row.add(1);
14                }
15                else {
16                    int sum = result.get(i - 1).get(j - 1)
17                            + result.get(i - 1).get(j);
18
19                    row.add(sum);
20                }
21            }
22
23            result.add(row);
24        }
25
26        return result;
27    }
28}