class Solution {
    public int findKthLargest(int[] nums, int k) {
        //have a min heap, keep the size of it to k by the end you will 
        //have k largest elements and top will be kth. 
        PriorityQueue<Integer> q = new PriorityQueue<>(); 
        for(int i : nums){
            q.offer(i); 
            if(q.size()>k) q.poll(); 
        }
        return q.poll(); 
    }
}
