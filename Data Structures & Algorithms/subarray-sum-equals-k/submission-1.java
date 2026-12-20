class Solution {
    public int subarraySum(int[] nums, int k) {
        //with a prefix array you can calc the sum of a subarray in O(1) by 
        //taking differenceyour prefix and prefix the index before range 
        //you want, we can take adv of this by storing prefixes, then 
        //given a prefix if that prefix - something we stored == k then 
        //we know we got a prefix of size k, hence we store counts of our 
        //prefix and any time condition passes we add that count to our output
        HashMap<Integer, Integer> mp = new HashMap<>(); 
        int count = 0; 
        mp.put(0, 1); 
        int sum = 0; 
        for(int i : nums){
            sum += i; 
            if(mp.containsKey(sum-k)){
                count += mp.get(sum-k); 
            }
            mp.put(sum, mp.getOrDefault(sum, 0)+1); 
        }
        return count; 
    }
}