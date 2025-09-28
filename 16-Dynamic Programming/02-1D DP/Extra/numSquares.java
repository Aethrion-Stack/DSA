
/**
 * 279. Perfect Squares
 * Medium
 *
 * Given an integer n, return the least number of perfect square numbers that
 * sum to n.
 *
 * A perfect square is an integer that is the square of an integer;
 * e.g. 1, 4, 9, 16 are perfect squares, while 3 and 11 are not.
 *
 * Example 1:
 * Input: n = 12
 * Output: 3
 * Explanation: 12 = 4 + 4 + 4
 *
 * Example 2:
 * Input: n = 13
 * Output: 2
 * Explanation: 13 = 4 + 9
 *
 * Constraints:
 * 1 <= n <= 10^4
 */

import java.util.Arrays;

class Solution02 {
    public int numSquares(int n) {
        // dp[i] will store the minimum number of perfect squares whose sum is i
        int[] dp = new int[n + 1];

        // Initially fill dp with a very large value because we want to take minimum later
        Arrays.fill(dp, Integer.MAX_VALUE);

        // Base case: to make 0 we need 0 squares
        dp[0] = 0;

        // Build the dp array for every number from 1 to n
        for (int i = 1; i <= n; i++) {
            // Try every perfect square less than or equal to i
            for (int j = 1; j * j <= i; j++) {
                int square = j * j;  // current perfect square

                // If we use this square, the remaining sum is (i - square)
                // dp[i - square] already has the minimum squares for that remainder
                // Add 1 for the square we are using now
                dp[i] = Math.min(dp[i], 1 + dp[i - square]);
            }
        }

        // dp[n] now contains the minimum number of squares to sum to n
        return dp[n];
    }
}
