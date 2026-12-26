class Solution {
    public int minCostConnectPoints(int[][] points) {
        //the weight behind the points is the manhatten dist.
        //each element of points is a node, we need to create an adj list
        //for every point you need the distance to every other point then 
        //hashmap will have point1 : List (weight, point)...
        
        //take all points of a given point add it to minheap, and do prims
        HashMap<int[], ArrayList<Point>> mp = new HashMap<>(); 
        for(int[] point : points){
            mp.put(point, new ArrayList<Point>()); 
        }
        for(int i = 0; i < points.length; i++){
            for(int j = 0; j < points.length; j++){
                if(i == j) continue; 
                int x1 = points[i][0];
                int x2 = points[j][0]; 
                int y1 = points[i][1]; 
                int y2 = points[j][1]; 
                int w = Math.abs(x1 - x2) + Math.abs(y1 - y2);
                Point d = new Point(points[j], w); 
                Point d2 = new Point(points[i], w); 
                mp.get(points[i]).add(d); 
                mp.get(points[j]).add(d2); 
            }
        }
        HashSet<int[]> visit = new HashSet<>(); 
        visit.add(points[0]); 
        int out = 0; 
        PriorityQueue<Point> q = new PriorityQueue<>
        ((a, b) -> Integer.compare(a.w, b.w)); 
        for(Point p : mp.get(points[0])){
            q.add(p); 
        }
        while(visit.size() < points.length){
            Point curr = q.poll(); 
            if(visit.contains(curr.p)) continue; 
            out += curr.w; 
            visit.add(curr.p); 
            for(Point p : mp.get(curr.p)){
                if(!visit.contains(p)){
                    q.add(p); 
                }
            }
        }
        return out; 
    }
    public class Point {
        int[] p; 
        int w; 
        public Point(int[] point, int weight){
            p = point; 
            w = weight; 
        }
    }
}
