import java.util.ArrayList;
import java.util.List;
/* Approach:
     Step 1:Use four boundaries: top, bottom, left, right to track the layer you're traversing.
     Step 2:Traverse in 4 directions (right → down → left → up), updating the boundaries
            after each direction,and repeat until all elements are visited.
 */
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();

        // Step 1: Initialize the four boundaries
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        // Step 2: Traverse the matrix in spiral order
        while (top <= bottom && left <= right) {

            // ➡ Traverse from Left to Right
            for (int i = left; i <= right; i++) {
                result.add(matrix[top][i]);
            }
            top++; // Move top boundary down

            // ⬇ Traverse from Top to Bottom
            for (int i = top; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }
            right--; // Move right boundary left

            // ⬅ Traverse from Right to Left (only if top ≤ bottom)
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result.add(matrix[bottom][i]);
                }
                bottom--; // Move bottom boundary up
            }

            // ⬆ Traverse from Bottom to Top (only if left ≤ right)
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(matrix[i][left]);
                }
                left++; // Move left boundary right
            }
        }

        return result;
    }
}


public class spiralOrder {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // Matrix initialization.
        int[][] matrix = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };
        
        List<Integer> ans = solution.spiralOrder(matrix);
        
        for (int num : ans) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
