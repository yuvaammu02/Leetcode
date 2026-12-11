// Last updated: 11/12/2026, 09:58:53
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        int count =0;
4         Arrays.sort(nums);
5        for(int i =0;i<nums.length-1;i++){
6                if(nums[i] == nums[i+1]){
7                   count++;
8                }
9        }
10        if(count >= 1){
11            return true;
12        }
13    return false;
14    }
15}