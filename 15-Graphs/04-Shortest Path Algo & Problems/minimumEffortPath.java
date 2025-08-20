import java.util.*;

class Solution7 {
    public int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;

        // Distance (effort) array initialized with infinity
        // dist[r][c] = minimum effort required to reach cell (r, c)
        int[][] dist = new int[n][m];
        for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);

        // Min-Heap (PriorityQueue) to always expand the path with least effort first
        // Format: {effort, row, col}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        // Start from (0,0) with effort = 0
        pq.offer(new int[]{0, 0, 0});
        dist[0][0] = 0;

        // Visited matrix to skip already finalized nodes
        boolean[][] visited = new boolean[n][m];

        // Directions for moving in 4 directions (right, left, up, down)
        int[][] directions = {
            {0,1},   // right
            {0,-1},  // left
            {-1,0},  // up
            {1,0}    // down
        };

        while (!pq.isEmpty()) {
            // Pop the cell with the smallest current effort
            int[] cur = pq.poll();
            int effort = cur[0];
            int r = cur[1];
            int c = cur[2];

            // If already visited, skip
            if (visited[r][c]) continue;
            visited[r][c] = true;

            // If we've reached the bottom-right cell, return the minimum effort
            if (r == n-1 && c == m-1) {
                return effort;
            }

            // Explore all 4 neighbors
            for (int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                // Check bounds
                if (nr >= 0 && nr < n && nc >= 0 && nc < m) {
                    // Calculate effort for this neighbor
                    // max(current path effort, height difference between cells)
                    int newEffort = Math.max(effort, Math.abs(heights[nr][nc] - heights[r][c]));

                    // If we found a better (smaller) effort for (nr, nc), update it
                    if (newEffort < dist[nr][nc]) {
                        dist[nr][nc] = newEffort;
                        pq.offer(new int[]{newEffort, nr, nc});
                    }
                }
            }
        }

        return -1; // Should never reach here
    }
}
