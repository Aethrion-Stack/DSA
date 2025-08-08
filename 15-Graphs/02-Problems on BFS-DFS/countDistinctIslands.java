/*
  Given a boolean 2D matrix grid of size n * m. You have to find the number of distinct 
  islands where a group of connected 1s (horizontally or vertically) forms an island. 
  Two islands are considered to be distinct if and only if one island is not equal to
   another (not rotated or reflected).
 */
/*
Input:
grid[][] = [[1, 1, 0, 1, 1],
            [1, 0, 0, 0, 0],
            [0, 0, 0, 0, 1],
            [1, 1, 0, 1, 1]]

Output: 3

Explanation:
grid[][] = [[1, 1, 0, 1, 1], 
            [1, 0, 0, 0, 0], 
            [0, 0, 0, 0, 1], 
            [1, 1, 0, 1, 1]]

Same colored islands are equal.
We have 4 islands, but 2 of them are equal,
So we have 3 distinct islands.
*/


import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

// numDistinctIslands2
class Solution12 {
    private void bfs(int startRow, int startCol, int[][] vis, int[][] grid, List<String> shape) {
        vis[startRow][startCol] = 1;
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[] { startRow, startCol });
        int n = grid.length;
        int m = grid[0].length;

        // Directions for up, right, down, left
        int[][] directions = {
                { -1, 0 }, // up
                { 0, 1 }, // right
                { 1, 0 }, // down
                { 0, -1 } // left
        };

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int row = curr[0];
            int col = curr[1];

            // Record relative position
            shape.add((row - startRow) + "," + (col - startCol));

            for (int[] dir : directions) {
                int nRow = row + dir[0];
                int nCol = col + dir[1];

                if (nRow >= 0 && nRow < n && nCol >= 0 && nCol < m &&
                        grid[nRow][nCol] == 1 && vis[nRow][nCol] == 0) {
                    vis[nRow][nCol] = 1;
                    q.add(new int[] { nRow, nCol });
                }
            }
        }
    }

    public int countDistinctIslands(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] vis = new int[n][m];
        Set<String> distinctShapes = new HashSet<>();

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < m; col++) {
                if (grid[row][col] == 1 && vis[row][col] == 0) {
                    List<String> shape = new ArrayList<>();
                    bfs(row, col, vis, grid, shape);
                    distinctShapes.add(String.join(";", shape));
                }
            }
        }

        return distinctShapes.size();
    }
}
