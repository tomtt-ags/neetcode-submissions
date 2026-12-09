public class Solution {
    private int[][] directions = {{1, 0}, {-1, 0},
                                  {0, 1}, {0, -1}};
    private int INF = 2147483647;
    private int ROWS, COLS;

    public void islandsAndTreasure(int[][] grid) {
        ROWS = grid.length;
        Queue<int[]> q = new LinkedList<>();
        COLS = grid[0].length;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (grid[r][c] == 0) {
                    q.add(new int[]{r, c});
                }
            }
        }

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int row = curr[0], col = curr[1];
            for (int[] dir : directions) {
                int nr = row + dir[0], nc = col + dir[1];
                if (nr >= 0 && nr < ROWS && nc >= 0 && nc < COLS &&
                    grid[nr][nc] == INF) {
                    grid[nr][nc] = grid[row][col] + 1;
                    q.add(new int[]{nr, nc});
                }
            }
        }
    }
}