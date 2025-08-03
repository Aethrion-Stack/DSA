
/* To rotate a matrix 90 degrees clockwise, we can break the task into two 
   primary steps: transpose the matrix and reverse each row. 
   
   Approach Summary: For 90 degrees Clockwise
Transpose the matrix – Swap matrix[i][j] with matrix[j][i].
Reverse each row – Reverse every row of the transposed matrix.

Approach Summary: For 90 degrees Counter Clockwise (Anti-Clockwise)
Transpose the matrix – Swap matrix[i][j] with matrix[j][i].
Reverse each row – Reverse every col of the transposed matrix.
*/

// Optimal Approach (TC 0ms)
class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;

        // 🔁 Step 1: Transpose the matrix
        // Transpose: Flip across the diagonal so that matrix[i][j] becomes matrix[j][i].
        // We swap elements only once (for j > i) to avoid re-swapping.
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                // Use temp to hold one value during the swap so we don’t lose data
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // 🔁 Step 2: Reverse each row
        // Reverse Rows: After transpose, reverse each row to rotate the matrix 90° clockwise.
        // Swap left and right elements in each row using temp.
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                // Again, temp is used to safely exchange elements
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][n - j - 1];
                matrix[i][n - j - 1] = temp;
            }
        }
    }
}

