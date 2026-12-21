// Last updated: 21/12/2026, 11:36:12
1class Solution {
2    public int[][] matrixReshape(int[][] mat, int r, int c) {
3        int ro = mat.length;
4        int co = mat[0].length;
5        int[][] res = new int[r][c];
6        if((ro*co) != r * c){
7            return mat;
8        }
9        for(int i =0;i<ro*co;i++){
10              res[i/c][i%c] =mat[i/co][i%co];
11        }
12        return res;
13    }
14}