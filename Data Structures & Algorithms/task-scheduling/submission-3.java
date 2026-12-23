class Solution {
    public int leastInterval(char[] tasks, int n) {
        //we want to process character which needs most cycles, take that character
        //from a heap (remove it) decrement one from it and now that character is
        //in cool down, so add it to a queue with (count, time + n) when time  == 
        //time + n add it back to the queue, if count = 0 then just remove it. 
        //keep going until both the heap and queue is empty then return the time. 
        PriorityQueue<Integer> mq = new PriorityQueue<>(Collections.reverseOrder()); 
        Queue<int[]> q = new ArrayDeque<>(); 
        HashMap<Character, Integer> mp = new HashMap<>(); 
        for(char c : tasks){
            mp.put(c, mp.getOrDefault(c, 0) + 1); 
        }
        for(int i : mp.values()){
            mq.add(i); 
        }
        int time = 0; 
        while(!mq.isEmpty() || !q.isEmpty()){
            time++; 
            if(!mq.isEmpty()){
                int curr = mq.poll(); 
                curr--;
                if(curr > 0){ 
                    int coolDown = time + n; 
                    int[] node = {curr, coolDown}; 
                    q.add(node); 
                }
            }
            if(!q.isEmpty() && q.peek()[1] == time){
                int[] tmp = q.poll(); 
                mq.add(tmp[0]); 
            }
        }
        return time; 
    }
}
