class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> res= new HashMap<>();
        for(String s: strs){
            int[] charA= new int[26];
            for(char c: s.toCharArray()){
                charA[c-'a']++;
            }
            String str= Arrays.toString(charA);
            res.putIfAbsent(str, new ArrayList<>());
            res.get(str).add(s);
        }
        return new ArrayList<>(res.values());
    }
}
