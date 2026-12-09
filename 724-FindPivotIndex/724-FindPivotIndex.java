// Last updated: 09/12/2026, 09:28:39
1class Solution {
2    public int pivotIndex(int[] nums) {
3        int t =0;
4        for(int num : nums){
5            t += num;
6        }
7        int l =0;
8        for(int i =0;i<nums.length;i++){
9             int r = t-l-nums[i];
10             if(l == r)
11                return i;
12             l += nums[i];
13        }
14        return -1;
15    }
16}