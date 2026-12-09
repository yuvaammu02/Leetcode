// Last updated: 09/12/2026, 15:21:20
1class Solution {
2    public int minSubArrayLen(int target, int[] nums) {
3        int l =0;
4        int s =0;
5        int min =Integer.MAX_VALUE;
6        for(int r =0;r < nums.length;r++){
7            s += nums[r];
8            while(s >= target){
9              int len = r-l+1;
10              min = Math.min(min,len);
11            s -= nums[l];
12            l++;
13            }
14        }
15      if(min == Integer.MAX_VALUE){
16        return 0;
17      }
18      return min;
19    }
20}