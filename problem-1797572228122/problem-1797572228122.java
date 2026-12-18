// Last updated: 18/12/2026, 11:07:08
1class Solution {
2    public boolean isPerfectSquare(int num) {
3        long l =0;
4        long r = num;
5        while(l <= r){
6            long m = (l + r)/2;
7            if(m * m == num){
8                return true;
9            }
10            else if(m *m < num){
11                l = m+1;
12            }
13            else{
14                r = m-1;
15            }
16        }
17        return false;
18    }
19}