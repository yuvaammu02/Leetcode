// Last updated: 12/12/2026, 14:06:04
1class Solution {
2    public boolean checkInclusion(String s1, String s2) {
3        char[] a = s1.toCharArray();
4        Arrays.sort(a);
5        int i=0;
6        int j=a.length-1;
7        while(j<s2.length()){
8            String s3=s2.substring(i,j+1);
9            if(func(a,s3)){
10                return true;
11            }
12            i++;
13            j++;
14        }
15        return false;
16    }
17    public static boolean func(char[] a,String s3){
18        char[] b = s3.toCharArray();
19        Arrays.sort(b);
20        if(Arrays.equals(a,b)){
21            return true;
22        }
23        return false;
24    }
25}