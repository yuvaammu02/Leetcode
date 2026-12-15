// Last updated: 15/12/2026, 14:28:48
1class Solution {
2    public int numSubarrayProductLessThanK(int[] nums, int k) {
3        int c=0;
4        int n = nums.length;
5        for(int i =0;i<n;i++){
6            long pr = 1;
7            for(int j = i;j<n;j++){
8                pr *= nums[j];
9               if(pr < k){
10                  c++;
11               }
12               else{
13                break;
14               }
15            }
16        }
17        return c;
18    }
19}