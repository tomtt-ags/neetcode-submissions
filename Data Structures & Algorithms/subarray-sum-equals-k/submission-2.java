class Solution {
    public int subarraySum(int[] nums, int k) {
        // Prefix sums: if prefix[j] is the sum of nums[0..j], then the sum of
        // any subarray nums[i+1..j] is prefix[j] - prefix[i].
        //
        // So a subarray ending at j sums to k exactly when some earlier prefix
        // equals (prefix[j] - k). As we scan, we keep a count of every prefix
        // sum seen so far. At each index, the number of subarrays ending here
        // that sum to k is the number of times (sum - k) has appeared before.
        //
        // Time: O(n), Space: O(n)

        HashMap<Integer, Integer> mp = new HashMap<>(); 
        // prefix sum -> times seen
        mp.put(0, 1); 
        // empty prefix, so subarrays starting at index 0 are counted
        int count = 0;
        int sum = 0;

        for (int num : nums) {
            sum += num;
            // each earlier prefix equal to sum - k marks the 
            //start of a subarray summing to k
            count += mp.getOrDefault(sum - k, 0);
            mp.put(sum, mp.getOrDefault(sum, 0) + 1);
        }
        return count;
                
    }
}