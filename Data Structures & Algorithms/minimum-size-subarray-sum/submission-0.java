class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l = 0; 
        int sum = 0; 
        int out = Integer.MAX_VALUE; 
        for(int r = 0; r < nums.length; r++) {
            sum += nums[r]; 
            while(l<=r && sum >= target){
                int wind =  (r-l) + 1; 
                if(wind < out) out = wind; 
                sum -= nums[l]; 
                l++; 
            }
        }
        if(out == Integer.MAX_VALUE) return 0; 
        return out; 
    }
}