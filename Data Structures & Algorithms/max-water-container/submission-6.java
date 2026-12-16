class Solution {
    public int maxArea(int[] heights) {
        int l = 0; 
        int r = heights.length - 1; 
        int max = Integer.MIN_VALUE; 
        while(l < r){
            int width = r - l; 
            int curr = Math.min(heights[l], heights[r]) * width; 
            max = Math.max(curr, max); 
            if(heights[l] <= heights[r]){
                l++; 
            } else {
                r--; 
            }
        }
        return max; 
    }
}
