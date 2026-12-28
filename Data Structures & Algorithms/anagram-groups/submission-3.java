class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res= new ArrayList<>();
        HashMap<String, List<String>> map= new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char[] carr= strs[i].toCharArray();
            Arrays.sort(carr);
            String sortedS= new String(carr);
            map.putIfAbsent(sortedS, new ArrayList<>());
            map.get(sortedS).add(strs[i]);
        }
        return new ArrayList<>(map.values());
    }
}
