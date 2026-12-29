class Solution {
    public boolean isValid(String s) {
        Stack<Character> q= new Stack<>();
        HashMap<Character, Character> map= new HashMap<>();
        map.put(')','(');
        map.put(']','[');
        map.put('}','{');
        for(char c:s.toCharArray()){
            if(map.containsKey(c)){
                if(!q.isEmpty() && q.peek()==map.get(c)){
                    q.pop();
                }else{
                    return false;
                }
            }else{
                q.add(c);
            }
        }
        return q.isEmpty();
        
    }
}
