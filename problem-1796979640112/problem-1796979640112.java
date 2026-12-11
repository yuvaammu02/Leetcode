// Last updated: 11/12/2026, 14:30:40
1class Solution {
2    public int repeatedStringMatch(String a, String b) {
3        StringBuilder sb = new StringBuilder();
4        int c =0;
5        while(sb.length() < b.length()){
6            sb.append(a);
7            c++;
8        }
9        if(sb.toString().contains(b)){
10            return c;
11        }
12        else{
13            sb.append(a);
14            c++;
15            if(sb.toString().contains(b)){
16                return c;
17            }
18            else{
19                return -1;
20            }
21        }
22    }
23}