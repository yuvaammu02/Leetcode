// Last updated: 24/12/2026, 10:01:38
1class Solution {
2    public String convert(String s, int numRows) {
3        String[] arr = new String[numRows];
4        if(numRows == 1){
5            return s;
6        }
7        int f =0;
8        int r =0;
9        Arrays.fill(arr,"");
10        for(char ch : s.toCharArray()){
11            arr[r] = arr[r] + ch;
12            if(r ==0){
13                f =0;
14            }
15            else if(r == numRows-1){
16                f =1;
17            }
18            if(f == 0) r++;
19            else if(f == 1) r--;
20        }
21        String res = "";
22        for(int i =0;i<arr.length;i++){
23            res += arr[i];
24        }
25        return res;
26    }
27}