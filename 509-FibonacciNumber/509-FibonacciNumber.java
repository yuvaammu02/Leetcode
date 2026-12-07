// Last updated: 07/12/2026, 10:20:55
1class Solution {
2    public int fib(int n) {
3       if(n==0){
4        return 0;
5       }
6       if(n == 1){
7        return 1;
8       }
9    return fib(n-1) + fib(n-2);
10    }
11}