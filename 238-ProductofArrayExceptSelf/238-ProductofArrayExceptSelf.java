// Last updated: 09/12/2026, 14:10:41
1class Solution {
2    public int[] productExceptSelf(int[] nums) {
3        int n = nums.length;
4        int[] res = new int[n];
5        int p = 1;
6        int s =1;
7        for(int i =0;i<n;i++){
8            res[i] = 1;
9        }
10        for(int i =0;i<n;i++){
11            res[i] *= p;
12            p *= nums[i];
13        }
14        for(int i = n-1;i>=0;i--){
15            res[i] *= s;
16            s *= nums[i];
17        }
18        return res;
19    }
20}