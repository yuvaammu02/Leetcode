// Last updated: 16/12/2026, 11:33:12
1class Solution {
2    public int hIndex(int[] citations) {
3        int n = citations.length;
4        Arrays.sort(citations);
5        for(int i =0;i<n;i++){
6            int h = n-i;
7            if(citations[i] >= h){
8                return h;
9            }
10        }
11        return 0;
12    }
13}