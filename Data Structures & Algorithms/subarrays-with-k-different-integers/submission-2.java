class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        //take every window with at least k, then every window with k + 1 and
        //take the difference as its not mono
        int a = atLeast(nums, k); 
        int b = atLeast(nums, k+1);
        return a - b;  
    }
    public int atLeast(int[] nums, int k){
        int l = 0; 
        int out = 0; 
        HashMap<Integer, Integer> mp = new HashMap<>(); 
        for(int r = 0; r < nums.length; r++){
            mp.put(nums[r], mp.getOrDefault(nums[r], 0) + 1); 
            while(mp.size() >= k){
                out += nums.length - r; 
                mp.put(nums[l], mp.get(nums[l])-1); 
                if(mp.get(nums[l]) == 0) mp.remove(nums[l]); 
                l++; 
            }
        }
        return out;
    }
}