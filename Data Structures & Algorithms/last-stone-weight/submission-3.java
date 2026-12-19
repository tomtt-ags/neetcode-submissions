class Solution {
    public int lastStoneWeight(int[] stones) {
        //we want to easily access the heaviest stones, in each iteration 
        //poll the two heaviest, if they are equal continue, if one is bigger
        //take the difference. 
        PriorityQueue<Integer> q = new PriorityQueue<>(Collections.reverseOrder()); 
        for(int i : stones){
            q.add(i); 
        }
        while(q.size() > 1){
            int a = q.poll(); 
            int b = q.poll(); 
            if(a == b){
                continue; 
            } else {
                q.add(Math.abs(a - b)); 
            }
        }
        if(q.isEmpty()) return 0; 
        return q.poll(); 
    }
}
