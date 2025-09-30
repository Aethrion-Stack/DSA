/**
 * 343. Integer Break
 * 
 * Given an integer n, break it into the sum of k positive integers, where k >= 2,
 * and maximize the product of those integers.
 * 
 * Return the maximum product you can get.
 * 
 * Example 1:
 * Input: n = 2
 * Output: 1
 * Explanation: 2 = 1 + 1, 1 × 1 = 1.
 * 
 * Example 2:
 * Input: n = 10
 * Output: 36
 * Explanation: 10 = 3 + 3 + 4, 3 × 3 × 4 = 36.
 * 
 * Constraints:
 * 2 <= n <= 58
 */

class Solution08 {
    public int integerBreak(int n) {
        
        // dp[i] will store the maximum product 
        // obtainable by breaking the integer i into at least 2 parts
        int[] dp = new int[n + 1];

        // Base cases:
        // dp[1] = 1 (though not directly used, helps in recursion-like building)
        // dp[2] = 1 (since 2 = 1 + 1 → product = 1)
        dp[1] = 1;
        dp[2] = 1;

        // Build the dp array from 3 up to n
        for (int i = 3; i <= n; i++) {
            // Try breaking i into two parts: j and (i - j)
            for (int j = 1; j < i; j++) {
                
                // Two possibilities:
                // 1. Stop splitting further: j * (i - j)
                // 2. Split (i - j) further: j * dp[i - j]
                // Take the maximum of these and update dp[i]
                dp[i] = Math.max(dp[i], Math.max(j * (i - j), j * dp[i - j]));
            }
        }

        // Final result: maximum product for breaking n
        return dp[n];
    }
}
