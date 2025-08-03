import java.util.*;

class Solution2 {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;         // Total number of rows
        int cols = grid[0].length;      // Total number of columns

        // Queue to perform BFS; stores {row, col, time}

 /*      We use int[] instead of Integer because:
        Each element we store in the queue represents a position in the grid (row, column) and time it got rotten.
        So we need to store multiple values together: [row, col, time]
        Java doesn't support tuples like Python, so we use int[] to group these values.
        If we used Integer, it would only store a single number — which is not enough.
        Example: queue.offer(new int[]{i, j, 0}); // i = row, j = col, 0 = initial time
 */

        Queue<int[]> queue = new LinkedList<>();

        int freshOranges = 0;  // Counter to track number of fresh oranges

        // Step 1: Add all initially rotten oranges to the queue and count fresh ones
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 2) {
                    queue.offer(new int[]{i, j, 0});  // Rotten orange with time = 0
                } else if (grid[i][j] == 1) {
                    freshOranges++;  // Found a fresh orange
                }
            }
        }

        // 4 possible directions: up, down, left, right
        int[][] directions = {                                       // 0  1
             {-1, 0},  // up    → move 1 row up: row - 1             // 0
             {1, 0},   // down  → move 1 row down: row + 1           // 1
             {0, -1},  // left  → move 1 column left: col - 1        // 2
             {0, 1}    // right → move 1 column right: col + 1       // 3
         };

        int timeElapsed = 0;  // Tracks the total time taken

        // Step 2: BFS to rot adjacent fresh oranges
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int r = current[0];
            int c = current[1];
            int time = current[2];

            timeElapsed = Math.max(timeElapsed, time);  // Update max time at each level

            // Check all 4 neighbors of the current cell
            for (int[] dir : directions) {  // Note: int[] dir iterates over the 2D directions array in row wise fashion 
                int newRow = r + dir[0];    //       i.e 0 - 3 ,eg: int[0] dir = {-1, 0} and for it the dir[0] = -1 & dir[1] = 0
                int newCol = c + dir[1];    

             /*
              * This loop executes 4 times, one for each direction i.e Up ,Down ,Left ,Right:
              *
              * 1. First iteration:
              *    dir = {-1, 0} → move up
              *    newRow = r - 1 → go one row up
              *    newCol = c     → stay in the same column
              *
              * 2. Second iteration:
              *    dir = {1, 0} → move down
              *    newRow = r + 1 → go one row down
              *    newCol = c     → same column
              *
              * 3. Third iteration:
              *    dir = {0, -1} → move left
              *    newRow = r     → same row
              *    newCol = c - 1 → go one column left
              *
              * 4. Fourth iteration:
              *    dir = {0, 1} → move right
              *    newRow = r     → same row
              *    newCol = c + 1 → go one column right
              *
              * These calculations allow us to easily access the 4 neighboring cells
              * from the current cell (r, c) without writing separate if/else conditions.
              */

                // Check bounds and if the neighboring cell has a fresh orange
                if (newRow >= 0 && newRow < rows &&
                    newCol >= 0 && newCol < cols &&
                    grid[newRow][newCol] == 1) {

              /*
              * Breakdown of the condition:
              *
              * newRow >= 0
              *     → Ensures we're not moving above the top boundary of the grid
              *       (prevents negative row index).
              *
              * newRow < rows
              *     → Ensures we're not moving below the bottom boundary of the grid
              *       (index stays within total row count).
              *
              * newCol >= 0
              *     → Ensures we're not moving left outside the grid.
              *
              * newCol < cols
              *     → Ensures we're not moving right outside the grid.
              *
              * grid[newRow][newCol] == 1
              *     → Ensures the neighboring cell contains a fresh orange (value 1),
              *       which can now be rotted by the current rotten orange.
              */

                    // Rot the fresh orange
                    grid[newRow][newCol] = 2;

                    // Enqueue the newly rotten orange with time + 1
                    queue.offer(new int[]{newRow, newCol, time + 1});

                    // Decrease the count of fresh oranges
                    freshOranges--;
                }
            }
        }

        // Step 3: If any fresh oranges remain, return -1 (impossible to rot all)
        return (freshOranges == 0) ? timeElapsed : -1;
    }
}
