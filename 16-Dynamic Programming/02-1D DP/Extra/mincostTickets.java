/**
 * 983. Minimum Cost For Tickets
 * Medium
 *
 * You have planned some train traveling one year in advance. The days of the
 * year
 * in which you will travel are given as an integer array 'days'. Each day is an
 * integer from 1 to 365.
 *
 * Train tickets are sold in three different ways:
 * - A 1-day pass is sold for costs[0] dollars
 * - A 7-day pass is sold for costs[1] dollars
 * - A 30-day pass is sold for costs[2] dollars
 *
 * The passes allow that many days of consecutive travel.
 * For example, a 7-day pass bought on day 2 covers days 2,3,4,5,6,7,8.
 *
 * Return the minimum number of dollars you need to travel every day in 'days'.
 *
 * Example 1:
 * Input: days = [1,4,6,7,8,20], costs = [2,7,15]
 * Output: 11
 * Explanation:
 * - Buy 1-day pass on day 1 → cost = 2
 * - Buy 7-day pass on day 6 → covers days 6-12 → cost = 7
 * - Buy 1-day pass on day 20 → cost = 2
 * Total = 11
 *
 * Example 2:
 * Input: days = [1,2,3,4,5,6,7,8,9,10,30,31], costs = [2,7,15]
 * Output: 17
 * Explanation:
 * - Buy 30-day pass on day 1 → covers days 1-30 → cost = 15
 * - Buy 1-day pass on day 31 → cost = 2
 * Total = 17
 *
 * Constraints:
 * 1 <= days.length <= 365
 * 1 <= days[i] <= 365
 * days is in strictly increasing order
 * costs.length == 3
 * 1 <= costs[i] <= 1000
 */

class Solution03 {
    public int mincostTickets(int[] days, int[] costs) {
        int lastDay = days[days.length - 1];  // last travel day
        int[] dp = new int[lastDay + 1];      // dp[i] = min cost to cover up to day i

        boolean[] travel = new boolean[lastDay + 1];
        for (int day : days) {
            travel[day] = true;  // mark travel days
        }

        for (int i = 1; i <= lastDay; i++) {
            if (!travel[i]) {
                dp[i] = dp[i - 1];  // no travel today, cost same as yesterday
                continue;
            }

            int cost1 = dp[i - 1] + costs[0];                      // 1-day pass
            int cost7 = dp[Math.max(0, i - 7)] + costs[1];        // 7-day pass
            int cost30 = dp[Math.max(0, i - 30)] + costs[2];      // 30-day pass

            dp[i] = Math.min(cost1, Math.min(cost7, cost30));     // take minimum
        }

        return dp[lastDay];  // min cost to cover all travel days
    }
}
