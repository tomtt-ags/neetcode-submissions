class Solution {
    public int[][] kClosest(int[][] points, int k) {
        //push every 'point' onto a min heap and then add a 
        //custom comparator, this is going to find the 
        //euclidean distance. 
        PriorityQueue<int[]> q = new PriorityQueue<>( 
            (b, a) -> Integer.compare(((a[0]*a[0])
            + (a[1]*a[1]))
            , ((b[0]*b[0]) + (b[1]*b[1]))
        )
        ); 
        int[][] kClosest = new int[k][2]; 
        for(int[] i : points){
            q.add(i); 
            if(q.size() > k) q.poll(); 
        }
        for(int i = 0; i < k; i++){
            kClosest[i] = q.poll(); 
        }
        return kClosest; 
    }
}
