// Last updated: 11/12/2026, 14:20:02
1class Solution {
2    public boolean repeatedSubstringPattern(String s) {
3       String str = s+s;
4       return str.substring(1,str.length()-1).contains(s);
5    }
6}