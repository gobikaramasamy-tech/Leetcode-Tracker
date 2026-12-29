// Last updated: 12/29/2026, 7:36:35 PM
1class Solution {
2    public int[] maxSlidingWindow(int[] nums, int k) {
3        List<Integer> res = new ArrayList<>();
4        Deque<Integer> deque = new LinkedList<>();
5
6        for (int idx = 0; idx < nums.length; idx++) {
7            int num = nums[idx];
8
9            while (!deque.isEmpty() && deque.getLast() < num) {
10                deque.pollLast();
11            }
12            deque.addLast(num);
13
14            if (idx >= k && nums[idx - k] == deque.getFirst()) {
15                deque.pollFirst();
16            }
17
18            if (idx >= k - 1) {
19                res.add(deque.getFirst());
20            }
21        }
22
23        return res.stream().mapToInt(i -> i).toArray();        
24    }
25}