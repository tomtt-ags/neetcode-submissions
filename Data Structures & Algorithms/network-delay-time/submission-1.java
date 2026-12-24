class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        //just carry out dijkstras. put the times into a hashmap, keep track of a max counter, if the 
        //hashmap size is not n then return -1.
        HashMap<Integer, ArrayList<Integer[]>> adj = new HashMap<>(); 
        for(int i = 1; i <= n; i++){
            adj.put(i, new ArrayList<Integer[]>()); 
        }
        for(int[] time : times) {
            int src = time[0]; 
            int des = time[1]; 
            int t = time[2]; 
            adj.get(src).add(new Integer[]{des, t}); 
        }
        HashSet<Integer> set = new HashSet<>(); 
        int out = 0; 
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0])); 
        minHeap.add(new int[]{0, k}); 
        while(!minHeap.isEmpty()) {
            int[] curr = minHeap.poll(); 
            int w1 = curr[0]; 
            int n1 = curr[1];
            if(set.contains(n1)) continue; 
            out = Math.max(out, w1); 
            set.add(n1); 
            for(Integer[] neighbors : adj.get(n1)){
                int w2 = neighbors[1]; 
                int n2 = neighbors[0]; 
                if(!set.contains(n2)){
                    minHeap.add(new int[]{w1 + w2, n2}); 
                }
            } 
        }
        if(set.size() != n) return -1; 
        return out; 
    }
}
