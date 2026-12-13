class Solution {
    HashMap<Integer, Integer> mp = new HashMap<>(); 
    public int climbStairs(int n) {
        if(n < 0) return 0; 
        if(n == 0) return 1; 
        if(mp.containsKey(n)) return mp.get(n); 
        mp.put(n, climbStairs(n-2) + climbStairs(n-1));
        return mp.get(n); 
    }
}
