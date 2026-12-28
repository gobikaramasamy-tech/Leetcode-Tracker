// Last updated: 12/28/2026, 2:08:47 PM
1class Solution {
2    public int arraySign(int[] nums) {
3        int g=0;
4        for(int i=0;i<nums.length;i++){
5            if(nums[i]==0){
6                return 0;
7            }
8            if(nums[i]<0){
9                g++;
10            }
11        }
12            if(g%2==0){
13                return 1;
14            }else{
15                return -1;
16            }
17        
18        
19    }
20}