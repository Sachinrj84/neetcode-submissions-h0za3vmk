class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map= new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char[] carr= strs[i].toCharArray();
            char[] count= new char[26];
            for(char c : carr){
                count[c-'a']++;
            }
            String key= new String(count);
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(strs[i]);
        }
        return new ArrayList<>(map.values());
    }
}
