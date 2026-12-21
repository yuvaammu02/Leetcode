// Last updated: 21/12/2026, 11:45:45
1class Solution {
2    public boolean searchMatrix(int[][] matrix, int target) {
3        int m = matrix.length;
4        int n = matrix[0].length;
5        int i =0;
6        int j = n-1;
7        while(i <m && j >=0){
8            if(matrix[i][j] == target){
9                return true;
10            }
11            else if(matrix[i][j] < target){
12                i++;
13            }
14            else{
15                j--;
16            }
17        }
18        return false;
19    }
20}