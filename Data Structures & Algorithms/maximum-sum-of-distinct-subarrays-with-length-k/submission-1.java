class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        //maintain a hashset to check duplicates
        //a window of size k that slides so naturally let r slide and move l
        //on each go. 
        long out = 0;
        if(nums.length < k) return out; 
        int l = 0;
        long sum = 0;  
        HashSet<Integer> set = new HashSet<>(); 
        for(int r = 0; r < nums.length; r++){
            while(set.contains(nums[r])){
                set.remove(nums[l]); 
                sum -= nums[l];
                l++; 
            }
            while(r-l+1 > k){
                sum -= nums[l]; 
                set.remove(nums[l]); 
                l++; 
            }
            if(r-l+1 < k){
                sum+=nums[r];
                set.add(nums[r]);
                continue; 
            }
            sum += nums[r]; 
            set.add(nums[r]); 
            out = Math.max(out, sum); 
        }
        return out; 
    }
}
