/*
1262. Greatest Sum Divisible by Three
Medium

Given an integer array nums, return the maximum possible sum of elements 
of the array such that it is divisible by three.

Example 1:
Input: nums = [3,6,5,1,8]
Output: 18
Explanation: Pick numbers 3, 6, 1 and 8. Their sum is 18 (maximum sum divisible by 3).

Example 2:
Input: nums = [4]
Output: 0
Explanation: Since 4 is not divisible by 3, do not pick any number.

Example 3:
Input: nums = [1,2,3,4,4]
Output: 12
Explanation: Pick numbers 1, 3, 4 and 4. Their sum is 12 (maximum sum divisible by 3).

Constraints:
1 <= nums.length <= 4 * 10^4
1 <= nums[i] <= 10^4
*/


class Solution14 {
    public int maxSumDivThree(int[] nums) {
        // dp[r] will store the maximum sum of numbers seen so far 
        // that gives remainder r when divided by 3
        int[] dp = new int[3];

        // Initialization:
        dp[0] = 0;                 // Sum of 0 is divisible by 3
        dp[1] = Integer.MIN_VALUE; // Initially, no sum gives remainder 1
        dp[2] = Integer.MIN_VALUE; // Initially, no sum gives remainder 2

        // Iterate over each number in the array
        for (int num : nums) {
            // Clone the current dp to temp so that updates for this number
            // do not interfere with calculations of other remainders
            int[] temp = dp.clone();

            // For each possible remainder r (0, 1, 2)
            for (int r = 0; r < 3; r++) {
                // Calculate new sum by adding current number to previous sum with remainder r
                int newSum = dp[r] + num;

                // Determine the new remainder when this sum is divided by 3
                int newR = ((newSum % 3) + 3) % 3;

                // Update temp[newR] with the maximum sum giving this remainder
                temp[newR] = Math.max(temp[newR], newSum);
            }

            // Transfer updated values back to dp for the next iteration
            dp = temp;
        }

        // After processing all numbers, dp[0] contains the maximum sum divisible by 3
        return dp[0];
    }
}


/*
Key Concepts:
1. Remainder DP: Track only the maximum sum for each remainder modulo 3 (0, 1, 2).
2. State Compression: Instead of a large DP array, a small 1D array of size 3 suffices.
3. Iterative Update: For each number, calculate new sums with previous remainders and update.
4. Max Sum: Always keep the maximum sum for each remainder to ensure the largest divisible sum.
5. Result: dp[0] holds the final maximum sum divisible by 3 after processing all numbers.
*/



// In Java, the % operator can return negative values if the dividend is negative.
// If we do:
//     int newR = newSum % 3;
// then newR might be negative, which causes ArrayIndexOutOfBoundsException.

// Fix: Ensure the remainder is always non-negative by doing:
// int newR = ((newSum % 3) + 3) % 3;
// This guarantees newR is always 0, 1, or 2, which are valid indices for dp[].
