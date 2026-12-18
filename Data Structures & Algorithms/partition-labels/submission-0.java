class Solution {
    public List<Integer> partitionLabels(String s) {
        HashMap<Character, Integer> mp = new HashMap<>(); 
        HashSet<Character> set = new HashSet<>(); 
        for(char c : s.toCharArray()){
            mp.put(c, mp.getOrDefault(c, 0) + 1); 
        }
        int l = 0; 
        List<Integer> out = new ArrayList<>(); 
        for(int r = 0; r < s.length(); r++){
            if(!set.contains(s.charAt(r))) set.add(s.charAt(r));
            mp.put(s.charAt(r), mp.get(s.charAt(r))-1); 
            if(mp.get(s.charAt(r)) == 0) set.remove(s.charAt(r)); 
            if(set.isEmpty()){
                out.add(r-l+1);
                l = r+1; 
            } 
        }
        return out; 
    }
}
