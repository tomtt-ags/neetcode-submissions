class Solution {
    public int subarraySum(int[] nums, int k) {
        //maintain a hashmap with the prefix sums from each index. 
        HashMap<Integer, Integer> preFix = new HashMap<>(); 
        int count = 0; 
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == k) count++; 
            for(int n : preFix.keySet()){
                int val = preFix.get(n) + nums[i]; 
                if(val == k) count++;
                preFix.put(n, val);  
            }
            preFix.put(i, nums[i]); 
        }
        return count; 
    }
}