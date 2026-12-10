// Last updated: 10/12/2026, 12:11:47
1class Solution {
2    public boolean canConstruct(String ransomNote, String magazine) {
3        int[] arr = new int[26];
4        for(int i =0;i<magazine.length();i++){
5            arr[magazine.charAt(i) - 'a']++;// calculate frequency of magazine
6        }
7        for(int i =0;i<ransomNote.length();i++){
8            arr[ransomNote.charAt(i) - 'a']--;// delete the corresponding frequency in ransomNote
9            if(arr[ransomNote.charAt(i)-'a'] < 0){
10                return false; //if that is negative 
11            }
12        }
13        return true;
14    }
15}