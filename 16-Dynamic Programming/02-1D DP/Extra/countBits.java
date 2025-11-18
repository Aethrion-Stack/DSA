<<<<<<< HEAD
/**
 * 338. Counting Bits
 * 
 * Given an integer n, return an array ans of length n + 1 
 * such that for each i (0 <= i <= n), 
 * ans[i] is the number of 1's in the binary representation of i.
 * 
 * Example 1:
 * Input: n = 2
 * Output: [0,1,1]
 * Explanation:
 * 0 --> 0
 * 1 --> 1
 * 2 --> 10
 * 
 * Example 2:
 * Input: n = 5
 * Output: [0,1,1,2,1,2]
 * Explanation:
 * 0 --> 0
 * 1 --> 1
 * 2 --> 10
 * 3 --> 11
 * 4 --> 100
 * 5 --> 101
 * 
 * Constraints:
 * 0 <= n <= 10^5
 * 
 * Follow up:
 * - It is very easy to come up with a solution with O(n log n) time complexity.
 * - Can you do it in linear time O(n) and possibly in a single pass?
 * - Can you do it without using any built-in function (like __builtin_popcount in C++)?
 */


class Solution10 {
    public int[] countBits(int n) {
        // dp[i] will store the number of 1s in the binary representation of i
        int[] dp = new int[n + 1];

        // Loop through all numbers from 1 to n
        for (int i = 1; i <= n; i++) {
            // Formula:
            // dp[i] = dp[i >> 1] + (i & 1)
            //
            // Explanation:
            //
            // 1. What does >> mean here?
            //    >> 1 is the bitwise right shift operator.
            //    This is the same as dividing by 2 and ignoring the remainder.
            //
            //    Examples:
            //    5 in binary = 101.   5 >> 1 = 10 (2 in decimal)
            //    7 in binary = 111.   7 >> 1 = 11 (3 in decimal)
            //
            //    So: i >> 1 is the same as integer division i // 2 in Python.
            //
            // ---------------------------------------------------------------
            //
            // 2. Why do we use this?
            //    Removing the last bit of i gives us a smaller number whose
            //    bit count we already know (from dp).
            //
            //    Example: i = 5 (binary 101)
            //    Remove last bit → 10 (binary) = 2 (decimal).
            //    We already know dp[2] (number of 1s in 2).
            //    Then just add +1 if the last bit of 5 was 1.
            //
            //    That’s why:
            //    dp[i] = dp[i >> 1] + (i & 1)
            //
            // ---------------------------------------------------------------
            //
            // 3. What does (i & 1) mean?
            //    & is the bitwise AND operator.
            //    (i & 1) checks whether the last bit is 1 or 0.
            //
            //    Examples:
            //    5 & 1 = 1  (101 & 001 = 001) → last bit is 1 (odd number)
            //    4 & 1 = 0  (100 & 001 = 000) → last bit is 0 (even number)
            //
            //    So:
            //    - If i is odd → add +1
            //    - If i is even → add +0
            //
            dp[i] = dp[i >> 1] + (i & 1);
        }

        return dp;
    }
}
=======
class Solution10 {
    public int[] countBits(int n) {
        
    }
}
>>>>>>> 894e6aa449aeb8dff16e7dfc936f58c21c34d0a2
