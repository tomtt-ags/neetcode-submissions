class Solution {
    public long maximumSumOfHeights(int[] heights) {
        Stack<Integer> increasing = new Stack<>(); 
        Stack<Integer> decreasing = new Stack<>();
        long total = 0;
        long out = 0;  
        for(int i : heights){
            total += i; 
        } 
        for(int i = 0; i < heights.length; i++){
            long change = 0; 
            long tmp = total; 
            for(int l = i; l >= 0; l--){
                if(!increasing.isEmpty() && increasing.peek() < heights[l]){
                    change += (heights[l] - increasing.peek());
                    int val = increasing.peek(); 
                    increasing.push(val); 
                    continue;  
                }
                increasing.push(heights[l]); 
            }
            for(int r = i; r < heights.length; r++){
                if(!decreasing.isEmpty() && decreasing.peek() < heights[r]){
                    change += (heights[r] - decreasing.peek()); 
                    int curr = decreasing.peek(); 
                    decreasing.push(curr); 
                    continue; 
                }
                decreasing.push(heights[r]); 
            }
            increasing.clear(); 
            decreasing.clear(); 
            tmp -= change; 
            out = Math.max(out, tmp); 
        }
        return out; 
    }
}
