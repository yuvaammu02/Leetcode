// Last updated: 09/12/2026, 14:08:34
1class Solution {
2    public int[] productExceptSelf(int[] nums) {
3        int n = nums.length;
4        int[] res = new int[n];
5        int p = 1;
6        for(int i =0;i<n;i++){
7            res[i] = p;
8            p *= nums[i];
9        }
10        int s = 1;
11        for(int i = n-1;i>=0;i--){
12            res[i] *= s;
13            s *= nums[i];
14        }
15        return res;
16    }
17}