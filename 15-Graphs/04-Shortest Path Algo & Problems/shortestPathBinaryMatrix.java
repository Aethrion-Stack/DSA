import java.util.LinkedList;
import java.util.Queue;

class Solution6 {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length; // Since grid is n x n

        // ✅ Step 1: Base case check 
        // If start (top-left) or end (bottom-right) cell is blocked, no path exists
        if (grid[0][0] != 0 || grid[n - 1][n - 1] != 0) {
            return -1;
        }

        // ✅ Step 2: Initialize queue for BFS
        Queue<int[]> queue = new LinkedList<>();
        // Push starting point {row, col, distance} → distance starts at 1
        queue.offer(new int[]{0, 0, 1});
        // Mark the starting cell as visited (to avoid revisiting it)
        grid[0][0] = 1;

        // ✅ Step 3: Define 8 possible directions (up, down, left, right + diagonals)
        // Each entry {dx, dy} represents how much you move in row (r) and column (c).
        int[][] directions = {
            {-1, -1}, {-1, 0}, {-1, 1},  // top-left,    top,    top-right
            {0, -1},           {0, 1},   // left,                right
            {1, -1}, {1, 0},   {1, 1}    // bottom-left, bottom, bottom-right
        };

        // ✅ Step 4: Standard BFS loop
        while (!queue.isEmpty()) {
            // Pop the current cell from queue
            int[] curr = queue.poll();
            int r = curr[0]; // row index
            int c = curr[1]; // col index
            int dist = curr[2]; // current path length

            // ✅ Step 5: If we reached destination (bottom-right corner), return distance
            if (r == n - 1 && c == n - 1) {
                return dist;
            }

            // ✅ Step 6: Explore all 8 directions from current cell
            for (int[] d : directions) {
                int nr = r + d[0]; // new row
                int nc = c + d[1]; // new col

                // Check boundaries + check if the new cell is not blocked (0 means free)
                if (nr >= 0 && nr < n && nc >= 0 && nc < n && grid[nr][nc] == 0) {
                    // Mark the cell as visited immediately (to avoid duplicate pushes)
                    grid[nr][nc] = 1;
                    // Add the new cell with distance increased by 1
                    queue.offer(new int[]{nr, nc, dist + 1});
                }
            }
        }

        // ✅ Step 7: If queue gets empty and destination not reached, return -1
        return -1;
    }
}
