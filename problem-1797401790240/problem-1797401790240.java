// Last updated: 16/12/2026, 11:46:30
1class Solution {
2    public String largestNumber(int[] nums) {
3        int m =0;
4        int n = nums.length;
5        for(int i =0;i<n-1;i++){
6            m = i;
7            for(int j = i+1;j<n;j++){
8                  String a = String.valueOf(nums[m]);
9                  String b = String.valueOf(nums[j]);
10                  if((b+a).compareTo(a+b) > 0){
11                       m = j;
12                  }
13
14            }
15            int t = nums[i];
16            nums[i] = nums[m];
17            nums[m] = t;
18        }
19        if(nums[0] == 0){
20          return "0";
21        }
22        String r = "";
23        for(int i =0;i<n;i++){
24            r += nums[i];
25        }
26        return r;
27    }
28}