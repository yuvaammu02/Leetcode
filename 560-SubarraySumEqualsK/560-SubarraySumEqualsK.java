// Last updated: 09/12/2026, 14:25:42
1class Solution {
2    public int subarraySum(int[] nums, int k) {
3        int n = nums.length;
4        int c =0;
5        int s =0;
6        Map<Integer,Integer> map = new HashMap<>();
7        map.put(0,1);
8        for(int i =0;i<n;i++){
9            s += nums[i];
10            int rem = s-k;
11            if(map.containsKey(rem)){
12                c += map.get(rem);
13            }
14        map.put(s,map.getOrDefault(s,0)+1);
15        }
16        return c;
17    }
18}