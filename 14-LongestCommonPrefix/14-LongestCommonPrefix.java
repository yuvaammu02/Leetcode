// Last updated: 10/12/2026, 12:20:10
1class Solution {
2    public String longestCommonPrefix(String[] strs) {
3       String pr = strs[0];
4       for(int i = 1;i<strs.length;i++){
5          while(!strs[i].startsWith(pr)){
6             pr = pr.substring(0,pr.length()-1);
7             if(pr.isEmpty()){
8                return ""; 
9             }
10          }
11       }
12          return pr;
13
14    }
15}