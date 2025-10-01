
/**
 * 746. Min Cost Climbing Stairs
 * Easy
 *
 * You are given an integer array cost where cost[i] is the cost of the i-th step on a staircase.
 * Once you pay the cost, you can either climb one or two steps.
 *
 * You can either start from step 0, or step 1.
 *
 * Return the minimum cost to reach the top of the floor (beyond the last step).
 *
 * Example 1:
 * Input: cost = [10, 15, 20]
 * Output: 15
 * Explanation: Cheapest is to start at step 1 (cost = 15) and climb two steps to reach the top.
 *
 * Example 2:
 * Input: cost = [1, 100, 1, 1, 1, 100, 1, 1, 100, 1]
 * Output: 6
 * Explanation: Cheapest is to start on step 0, and only take 1-step moves to reach the top with total cost = 6.
 *
 * Constraints:
 * - 2 <= cost.length <= 1000
 * - 0 <= cost[i] <= 999
 */

class Solution09 {
    public int minCostClimbingStairs(int[] cost) {

        // Edge case: if only 1 stair, you must pay that cost
        if (cost.length == 1) return cost[0];

        int n = cost.length;

        // dp[i] = minimum cost to reach step i
        // Note: we define dp[0] and dp[1] as "starting positions" before the first and second step,
        // so their cost is 0 (no cost just to stand there).
        int[] dp = new int[n + 1]; 
        dp[0] = 0;
        dp[1] = 0;

        // Recurrence relation:
        // To reach step i, you must come either from:
        //   - step (i-1), paying cost[i-1], OR
        //   - step (i-2), paying cost[i-2]
        //
        // So:
        //   dp[i] = min(dp[i-1] + cost[i-1], dp[i-2] + cost[i-2])
        for (int i = 2; i <= n; i++) {
            dp[i] = Math.min(dp[i-1] + cost[i-1], dp[i-2] + cost[i-2]);
        }

        // dp[n] = minimum cost to reach the "top" (beyond last stair)
        return dp[n]; 
    }
}
