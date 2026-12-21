// Last updated: 21/12/2026, 10:05:13
1class Solution {
2    public boolean searchMatrix(int[][] matrix, int target) {
3         int r = matrix.length;
4         int c = matrix[0].length;
5         int l = 0;
6         int rig = (r*c)-1;
7         while(l <= rig){
8            int m = l + (rig-l)/2;
9            int ri = m/c;
10            int ci = m%c;
11            int mid = matrix[ri][ci];
12            if(mid == target){
13                 return true;
14            }
15            else if(mid < target){
16                l = m+1;
17            }
18            else{
19                rig = m-1;
20            }
21         }
22         return false;
23    }
24}