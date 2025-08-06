import java.util.*;

class Solution6 {
    public int[][] updateMatrix(int[][] mat) {
        int rows = mat.length;       // Total number of rows
        int cols = mat[0].length;    // Total number of columns

        int[][] dist = new int[rows][cols];         // Output matrix to store the result (minimum distances)
        boolean[][] visited = new boolean[rows][cols];  // To keep track of visited cells

        Queue<int[]> q = new LinkedList<>();        // Queue for BFS: each element is {row, col, distance}

        // Step 1: Add all the 0s in the matrix to the queue and mark them visited
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (mat[i][j] == 0) {
                    q.offer(new int[]{i, j, 0});  // Add position and initial distance 0
                    visited[i][j] = true;         // Mark this cell as visited
                }
            }
        }

        // Step 2: Define the 4 possible movement directions (up, right, down, left)
        int[][] directions = {
            {-1, 0},  // move up
            {0, 1},   // move right
            {1, 0},   // move down
            {0, -1}   // move left
        };

        // Step 3: Perform BFS from all 0s simultaneously
        while (!q.isEmpty()) {
            int[] current = q.poll();        // Dequeue the front element
            int row = current[0];            // Current row
            int col = current[1];            // Current column
            int distance = current[2];       // Distance from nearest 0
           
            dist[row][col] = distance;       // Store the distance in the output matrix

            // Step 4: Explore all 4 adjacent directions from the current cell
            for (int[] dir : directions) {
                int newRow = row + dir[0];   // Compute the new row
                int newCol = col + dir[1];   // Compute the new column

                // Step 5: Check if the new cell is within bounds and not visited yet
                if (newRow >= 0 && newRow < rows &&
                    newCol >= 0 && newCol < cols &&
                    !visited[newRow][newCol]) {

                    visited[newRow][newCol] = true;  // Mark as visited
                    q.offer(new int[]{newRow, newCol, distance + 1});  // Add it to queue with updated distance
                }
            }
        }

        // Step 6: Return the final matrix with distances to the nearest 0
        return dist;
    }
}

/*
 * What this code does:
 *
 * 1. Treats all cells with value 0 as BFS starting points:
 *    - All positions having 0 are enqueued initially with distance 0.
 *    - These act as multiple BFS sources to spread out from.
 *
 * 2. Then spreads out to find the nearest 0 for each cell with value 1 using BFS:
 *    - From each 0, we check its 4 neighbors and update their distance
 *      if they are unvisited 1s.
 *    - We continue this process outward, layer by layer (like waves).
 *
 * 3. The first time a 1 is visited, it is guaranteed to be reached through
 *    the shortest path from the nearest 0 due to the nature of BFS.
 *    - Hence, we store that distance and mark it visited to prevent overwriting.
 *
 * This ensures every cell with 1 gets the minimum distance to any 0.
 */

// 👉 Why we assign distance immediately after popping from the queue:
//
// When we poll (row, col, distance) from the queue in BFS,
// we are visiting this cell for the first time.
// Since BFS explores nodes level by level (i.e., the closest cells first),
// the first time we reach a cell, it is guaranteed to be through the shortest path from a 0.
//
// So we immediately store the distance at this point:
//    dist[row][col] = distance;
//
// ✅ This ensures each cell gets its shortest distance from the nearest 0.
//    We should not update it later or wait, because future visits (if any) will only be longer.
//
// ------------------------------------------------------
// 🔍 Example:
//
// Input matrix row: [0, 1, 1]
//
// - Step 1: Enqueue all 0s. Here, (0,0) is added with distance = 0.
// - Step 2: BFS proceeds as:
//     (0,0) → distance = 0      → dist[0][0] = 0
//     (0,1) → distance = 1      → dist[0][1] = 1
//     (0,2) → distance = 2      → dist[0][2] = 2
//
// This ensures shortest distances are stored for every cell as soon as we reach them.
