// Last updated: 18/12/2026, 11:05:36
1class Solution {
2    public int findMin(int[] nums) {
3        int l =0;
4        int r = nums.length-1;
5        while(l < r){
6            if(nums[l] < nums[r]){
7                return nums[l];
8            }
9            int m = (l+r)/2;
10            if(nums[m] > nums[r]){
11                l = m+1;
12            }else{
13                r = m;
14            }
15            }
16            return nums[l];
17    }
18}