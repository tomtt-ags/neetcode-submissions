class Solution {
    public long countOfSubstrings(String word, int k) {
        //do atLeast(k) - atLeast(k+1). 
        long a = count(word, k); 
        long b = count(word, k+1); 
        return a - b; 
    }
    public long count(String word, int k){
        int l = 0; 
        HashSet<Character> set = new HashSet<>(); 
        set.add('a'); 
        set.add('e');
        set.add('i');
        set.add('o');
        set.add('u');
        HashMap<Character, Integer> mp = new HashMap<>(); 
        long out = 0; 
        long c = 0; 
        for(int r = 0; r < word.length(); r++){
            if(set.contains(word.charAt(r))){
                mp.put(word.charAt(r), mp.getOrDefault(word.charAt(r), 0) + 1); 
            } else {
                c++; 
            }
            while(mp.size() == 5 && c >= k){
                out += word.length() - r; 
                if(set.contains(word.charAt(l))){
                    mp.put(word.charAt(l), mp.get(word.charAt(l))-1); 
                    if(mp.get(word.charAt(l)) == 0) mp.remove(word.charAt(l)); 
                } else {c--;}
                l++; 
            }
        }
        return out; 
    }
}
