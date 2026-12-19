class KthLargest {
    PriorityQueue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());
    int k;  
    public KthLargest(int k, int[] nums) {
        for(int i = 0; i < nums.length; i++){
            q.add(nums[i]); 
        }
        this.k = k; 
    }
    
    public int add(int val) {
        //add the new val, then add k-1 elements to a tmp ArrayList, then store
        //peek of new list into an output variable and return. 
        q.add(val); 
        ArrayList<Integer> store = new ArrayList<>(); 
        int count = 1; 
        while(count < k){
            store.add(q.poll()); 
            count++; 
        }
        int out = q.peek(); 
        for(int i = 0; i < store.size(); i++){
            q.add(store.get(i)); 
        }
        return out; 
    }
}
