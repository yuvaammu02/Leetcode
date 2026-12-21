// Last updated: 21/12/2026, 09:37:48
1class Solution {
2    public int[][] construct2DArray(int[] original, int m, int n) {
3        int[][] mat = new int[m][n];
4        if(original.length == (m*n)){
5        for(int i =0;i<original.length;i++){
6            mat[i/n][i%n] += original[i];
7        }
8        }
9        else{
10            return new int[0][0];
11        }
12        return mat;
13    }
14}