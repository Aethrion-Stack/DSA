
import java.util.ArrayList;
import java.util.List;
/*
🔁 Logic Recap:
1. Each row in Pascal's Triangle contains binomial coefficients C(i, j).
2. The first value in every row is always 1.
3. Remaining values are calculated using:
      C(i, j) = C(i, j-1) * (i - j + 1) / j
4. This formula is derived from Pascal’s Rule and avoids factorials.
5. The approach is time and space efficient — O(numRows^2) time, O(1) extra space (not counting output).
*/
// TC 0ms
class Solution {
    public List<List<Integer>> generate(int numRows) {
        // Final result list to store all rows of Pascal's Triangle
        List<List<Integer>> result = new ArrayList<>();

        // Loop through each row index from 0 to numRows - 1
        for (int i = 0; i < numRows; i++) {
            // List to store current row's values
            List<Integer> curRow = new ArrayList<>();
            long ans = 1; // First value in every row is always 1
            curRow.add((int) ans);

            for (int j = 1; j <= i; j++) {
                ans = ans * (i - j + 1); // Numerator part
                ans = ans / j;           // Denominator part
                curRow.add((int) ans);   // Add computed value to row
            }

            // Add the current row to the final result
            result.add(curRow);
        }

        // Return the complete Pascal's Triangle
        return result;
    }
}
