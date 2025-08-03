
import java.util.*;
// Using BFS Traversal
class Solution3 {
    public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        int rows = image.length;
        int cols = image[0].length;

        int iniColor = image[sr][sc];

        // If the color is already what we want to change to, return as is
        if (iniColor == newColor) return image;

        // Queue to perform BFS; each element is {row, col}
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{sr, sc});

        // Change the color of starting pixel
        image[sr][sc] = newColor;

        // Direction vectors: up, right, down, left
        int[][] directions = {
            {-1, 0},  // up
            {0, 1},   // right
            {1, 0},   // down
            {0, -1}   // left
        };

        // BFS traversal
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int r = current[0];
            int c = current[1];

            // Explore all 4 directions
            for (int[] dir : directions) {
                int newRow = r + dir[0];
                int newCol = c + dir[1];

                // Check bounds and if the neighbor has the original color
                if (newRow >= 0 && newRow < rows &&
                    newCol >= 0 && newCol < cols &&
                    image[newRow][newCol] == iniColor) {

                    // Change the color and enqueue the new cell
                    image[newRow][newCol] = newColor;
                    queue.offer(new int[]{newRow, newCol});
                }
            }
        }

        return image;
    }
}




/* class Solution3 {

    // DFS function to recursively fill all connected pixels
    private void dfs(int row, int col,
        int[][] ans,              // Copy of the image (can be same as original if in-place)
        int[][] image,            // Original image
        int newColor,            // Color to be filled
        int delRow[], int delCol[], // Direction arrays for 4-directional movement
        int iniColor) {          // Initial color of the starting pixel

        // Change the current pixel color to newColor
        ans[row][col] = newColor;

        int n = image.length;
        int m = image[0].length;

        // Loop through 4 directions: up, right, down, left
        for(int i = 0; i < 4; i++) {
            int nrow = row + delRow[i];
            int ncol = col + delCol[i];

            // Check boundary conditions and ensure neighbor has the same initial color
            // Also ensure we haven't already colored this pixel
            if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m &&
                image[nrow][ncol] == iniColor && ans[nrow][ncol] != newColor) {
                // Recur for the neighboring pixel
                dfs(nrow, ncol, ans, image, newColor, delRow, delCol, iniColor);
            }
        }
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        int iniColor = image[sr][sc]; // Save the color of the starting pixel

        // Optional: Clone image if you don't want to modify the original
        // int[][] ans = new int[image.length][image[0].length];
        // for (int i = 0; i < image.length; i++)
        //     ans[i] = image[i].clone();

        int[][] ans = image; // In-place modification is okay here

        // Arrays to move in 4 directions: up, right, down, left
        int delRow[] = {-1, 0, +1, 0};
        int delCol[] = {0, +1, 0, -1};

        // Start DFS from the given starting pixel
        if (iniColor != newColor) // Only run if the color is different to avoid infinite recursion
            dfs(sr, sc, ans, image, newColor, delRow, delCol, iniColor);

        return ans; // Return the modified image
    }
}
 */