// Last updated: 12/12/2026, 14:14:32
1class Solution {
2    public List<Integer> findAnagrams(String s2, String s1) {
3          List<Integer> list = new ArrayList<>();
4        if(s1.length() > s2.length())
5          return list;
6      
7        char[] a = s1.toCharArray();
8        Arrays.sort(a);
9        int i=0;
10        int j=a.length-1;
11        while(j<s2.length()){
12            String s3=s2.substring(i,j+1);
13            if(func(a,s3)){
14                list.add(i);
15            }
16            i++;
17            j++;
18        }
19        return list;
20    }
21    public static boolean func(char[] a,String s3){
22        char[] b = s3.toCharArray();
23        Arrays.sort(b);
24        if(Arrays.equals(a,b)){
25            return true;
26        }
27        return false;
28    }
29 }