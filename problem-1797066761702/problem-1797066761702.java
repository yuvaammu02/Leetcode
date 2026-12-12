// Last updated: 12/12/2026, 14:42:41
1class Solution {
2    public List<List<String>> groupAnagrams(String[] strs) {
3       HashMap<String,List<String>> map = new HashMap<>();
4       for(String s: strs){
5        char[] ch=s.toCharArray();
6        Arrays.sort(ch);
7        String key=new String(ch);
8        if(!map.containsKey(key)){
9            map.put(key,new ArrayList<>());
10        }
11        map.get(key).add(s);
12       }
13return new ArrayList<>(map.values());
14    }
15}