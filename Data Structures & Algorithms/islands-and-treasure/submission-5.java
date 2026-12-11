class Solution {
    public void islandsAndTreasure(int[][] grid) {
        //we want to do multi source bfs from each treasure chest. so from each chest you fill out the layer with the 
        //corresponding value + mark as visited. If visited, out of bounds, -1 then ignore. 
        //loop through grid and push all treasure chests onto queue, thats the 0th layer. then just push on children and 
        //once a layer (so loop size) is done with increment the layer, then when you pop the child 
        //and process it if its valid change its value to layer value and mark cell as visited.
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}}; 
        int cols = grid[0].length; 
        int rows = grid.length; 
        Queue<int[]> bfs = new ArrayDeque<>(); 
        HashSet<String> set = new HashSet<>(); 
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if(grid[i][j] == 0){
                    bfs.add(new int[]{i, j});
                    set.add(i + "," + j);  
                }
            }
        }
        int layer = 1; 
        while(!bfs.isEmpty()) {
            int size = bfs.size(); 
            for(int i = 0; i < size; i++){
                int[] curr = bfs.poll(); 
                for(int[] dir : directions) {
                    int nr = curr[0] + dir[0]; 
                    int nc = curr[1] + dir[1]; 
                    if(nr < 0 || nr >= rows || nc < 0 || nc >= cols || grid[nr][nc] == -1
                    || set.contains(nr + "," + nc)) {
                        continue; 
                    }
                    grid[nr][nc] = layer; 
                    set.add(nr + "," + nc); 
                    bfs.add(new int[]{nr, nc}); 
                }
            }
            layer++; 
        }
    }
}
