class Solution {
    public boolean canPermutePalindrome(String s) {
        //palindrome if even number of duplicates and odd number of odds 
        if(s.length() == 1) return true; 
        HashMap<Character, Integer> mp = new HashMap<>(); 
        for(char c : s.toCharArray()){
            mp.put(c, mp.getOrDefault(c, 0) + 1); 
        }
        int even = 0; 
        int odd = 0; 
        for(int i : mp.values()){
            if(i%2 == 0){
                even += i; 
            } else {
                odd += 1; 
            }
        }
        if(odd > 0 && odd != 1) return false; 
        return true; 
    }
}
