class Solution {
    public int orangesRotting(int[][] grid) {
        //run multi source matrix bfs from every rotten orange. 
        //keep incrementing a timer till no fresh ones left.
        int[][] neigbors = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}}; 
        int rows = grid.length; 
        int cols = grid[0].length; 
        int min = 0; 
        int fresh = 0; 
        HashSet<String> visited = new HashSet<>(); 
        Queue<int[]> q = new ArrayDeque<>(); 
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i, j});
                    visited.add(i + "," + j); 
                }
                if(grid[i][j] == 1) fresh++; 
            }
        }
        while(fresh > 0 && !q.isEmpty()){
            int size = q.size(); 
            for(int i = 0; i < size; i++){
                int[] curr = q.poll(); 
                int r = curr[0]; 
                int c = curr[1];
                for(int[] neigh : neigbors){
                    int nr = r + neigh[0]; 
                    int nc = c + neigh[1]; 
                    if(nr < 0 || nr >= rows || nc < 0 || nc >= cols
                    || visited.contains(nr + "," + nc)){
                        continue; 
                    } else if(grid[nr][nc] == 1){
                        q.add(new int[]{nr, nc});
                        visited.add(nr + "," + nc); 
                        fresh--;  
                    }
                }
            }
            min++; 
        }
        return fresh == 0 ? min : -1; 
    }
}
