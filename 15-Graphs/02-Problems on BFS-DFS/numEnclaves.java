class Solution9 {
    public int numEnclaves(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        if (rows == 0 || cols == 0) return 0;

        // Step 1: Traverse all boundary cells
        // and call DFS on any land cell (value 1) found

        for (int i = 0; i < rows; i++) {
            // Left boundary
            if (grid[i][0] == 1) {
                dfs(grid, i, 0);
            }
            // Right boundary
            if (grid[i][cols - 1] == 1) {
                dfs(grid, i, cols - 1);
            }
        }

        for (int j = 0; j < cols; j++) {
            // Top boundary
            if (grid[0][j] == 1) {
                dfs(grid, 0, j);
            }
            // Bottom boundary
            if (grid[rows - 1][j] == 1) {
                dfs(grid, rows - 1, j);
            }
        }

        // Step 2: Count all remaining land cells (1s) 
        // which are not connected to boundary (i.e., enclaves)
        int count = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 1) count++;
            }
        }
        return count;
    }

    public void dfs(int[][] grid, int row, int col) {
        int rows = grid.length;
        int cols = grid[0].length;

        // Base case: return if out of bounds or not land
        if (row < 0 || row >= rows || col < 0 || col >= cols || grid[row][col] != 1) {
            return;
        }

        // Mark the land cell as visited by changing value from 1 to -1
        // So that we don’t count it as enclave later
        grid[row][col] = -1;

        // Recursive DFS in all 4 directions
        dfs(grid, row + 1, col); // down
        dfs(grid, row - 1, col); // up
        dfs(grid, row, col + 1); // right
        dfs(grid, row, col - 1); // left
    }
}
