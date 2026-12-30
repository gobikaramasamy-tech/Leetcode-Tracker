// Last updated: 12/30/2026, 12:11:33 PM
1class Solution {
2    public int[] twoSum(int[] nums, int target) {
3
4        for(int i=0;i<nums.length;i++){
5            for(int j=i+1;j<nums.length;j++){
6                if(nums[i]+nums[j] == target){
7                    return new int[]{i,j};
8                }
9            
10            }
11        }
12        return new int[]{};
13        
14    }
15}