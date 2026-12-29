// Last updated: 12/29/2026, 7:29:08 PM
1class Solution {
2    public int maxProfit(int[] prices) {
3        int buyPrice = prices[0];
4        int profit = 0;
5
6        for (int i = 1; i < prices.length; i++) {
7            if (buyPrice > prices[i]) {
8                buyPrice = prices[i];
9            }
10
11            profit = Math.max(profit, prices[i] - buyPrice);
12        }
13
14        return profit;        
15    }
16}