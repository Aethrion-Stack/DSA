/*  
  Revision Summary (for quick memory):
Step 1: Detect and mark all rows and columns that need to be zeroed.
Step 2: Update all relevant cells to 0 based on the markings 
*/
 // Optimal Solution (TC 1ms)
class Solution {
    public void setZeroes(int[][] matrix) {
        int n = matrix.length;        // Number of rows
        int m = matrix[0].length;     // Number of columns

        int[] row = new int[n];       // Row array to track zeroes
        int[] col = new int[m];       // Column array to track zeroes

        // Traverse the matrix:
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (matrix[i][j] == 0) {
                    // Mark ith index of row with 1
                    row[i] = 1;

                    // Mark jth index of col with 1
                    col[j] = 1;
                }
            }
        }

        // Set the rows and columns to zero based on the markers
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (row[i] == 1 || col[j] == 1) {
                    matrix[i][j] = 0;
                }
            }
        }
    }
}

public class setZeroes {
    public static void main(String[] args) {
        Solution sol = new Solution();

        int[][] matrix = {
            {1, 1, 1},
            {1, 0, 1},
            {1, 1, 1}
        };

        sol.setZeroes(matrix);

        System.out.println("The Final matrix is: ");
        for (int[] row : matrix) {
            for (int ele : row) {
                System.out.print(ele + " ");
            }
            System.out.println();
        }
    }
}
