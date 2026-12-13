class Solution {
    HashMap<Integer, Integer> mp = new HashMap<>(); 
    public int climbStairs(int n) {
        //now lets try bottom up. 
        if(n <= 2) return n; 
        //we start with our base cases, then use them 
        //to calc one above, move our curr pointer to calc
        //lower pointer to the previous highest. 
        int[] dp = {1, 2}; 
        int i = 3; 
        while(i <= n){
            int tmp = dp[1]; 
            dp[1] = dp[0] + dp[1]; 
            dp[0] = tmp; 
            i++; 
        }
        return dp[1]; 
    }
}
