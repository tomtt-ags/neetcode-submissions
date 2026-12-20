class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        //key fact a difference is divisible by k when both numbers on 
        //either end of your num[i-1], nums[j] have the same 
        //remainder when divided by k. So at an index we want to know 
        //how many times the remainder to k you see with that prefix 
        //has alr been seen. 
        HashMap<Integer, Integer> mp = new HashMap<>(); 
        mp.put(0, 1); 
        int sum = 0; 
        int count = 0; 
        for(int i : nums){
            sum += i; 
            int val = sum % k; 
            if(val < 0) val += k; 
            if(mp.containsKey(val)) count += mp.get(val); 
            mp.put(val, mp.getOrDefault(val, 0)+1); 
        }
        return count; 
    }
}