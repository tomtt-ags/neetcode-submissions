class Solution {
    public boolean canConstruct(String s, int k) {
        //a palindrom can have at most one unpaired
        //letter. 
        //focus on the odd counts, any time you have an odd 
        //that means a whole palindrome for that one odd case
        //if letters == k then true
        //so if the number of odds is >= k then we know 
        //we can't do this. so false. if k > no. of letters then 
        //false. 
        //othewise if odds alone is less than k we can return 
        //true as by now we will have a palindrome for each odd
        //and more even letters to make up for any remaining 
        //palindromes to get to k and we know we have at least
        //k letters, so if we have wayyy above k letters we 
        //could bring our evens all the way down to one. 
        if(k > s.length()) return false; 
        if(k == s.length()) return true; 
        int oddC = 0; 
        HashMap<Character, Integer> mp = new HashMap<>(); 
        for(Character c : s.toCharArray()){
            mp.put(c, mp.getOrDefault(c, 0) + 1); 
        }
        for(Map.Entry<Character, Integer> e : mp.entrySet()){
            int curr = e.getValue(); 
            if(curr % 2 != 0) {
                oddC++; 
            }
        }
        if(oddC <= k){
            return true; 
        } else {
            return false; 
        }
    }
}
