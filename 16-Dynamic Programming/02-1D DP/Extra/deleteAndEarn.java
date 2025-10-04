// 740. Delete and Earn
// Medium

// You are given an integer array nums.
// Your goal is to maximize the number of points you can earn by performing the following operation any number of times:
//
// Operation:
// 1. Pick any element nums[i] and earn nums[i] points.
// 2. After picking it, you must delete every element equal to:
//      - nums[i] itself,
//      - nums[i] - 1,
//      - nums[i] + 1.
//
// You can perform this operation repeatedly until no elements remain.
//
// Return the maximum number of points you can earn.
//
// Example 1:
// Input: nums = [3, 4, 2]
// Process:
//  - Pick 4 → earn 4 points, delete 3 → nums = [2]
//  - Pick 2 → earn 2 points → nums = []
// Total points = 6
// Output: 6
//
// Example 2:
// Input: nums = [2, 2, 3, 3, 3, 4]
// Process:
//  - Pick all 3's → earn 3 + 3 + 3 = 9 points, delete 2's and 4's
//  - No numbers left
// Total points = 9
// Output: 9
//
// Constraints:
// 1 <= nums.length <= 2 * 10^4
// 1 <= nums[i] <= 10^4

class Solution13 {
    public int deleteAndEarn(int[] nums) {
        // Step 1: Find the maximum number in nums
        // This determines the size of our 'points' and 'dp' arrays
        int maxVal = 0;
        for (int num : nums) {
            maxVal = Math.max(maxVal, num);
        }

        // Step 2: Build the points array
        // points[i] stores the total points we can earn if we take all occurrences of number i
        // Example: nums = [2,2,3,3,3,4] 
        // points[2] = 4 (2+2), points[3] = 9 (3+3+3), points[4] = 4 (4)
        int[] points = new int[maxVal + 1];
        for (int num : nums) {
            points[num] += num;
        }

        // Step 3: Initialize DP array
        // dp[i] will store the maximum points we can earn considering numbers from 0 to i
        int[] dp = new int[maxVal + 1];

        // Base cases:
        // If we only have number 0, max points = points[0]
        dp[0] = points[0];
        // If we only have numbers 0 and 1, choose the maximum between taking 0 or 1
        dp[1] = Math.max(points[0], points[1]);

        // Step 4: Fill DP array using recurrence
        for (int i = 2; i <= maxVal; i++) {
            // Two choices for number i:
            // 1. Skip i: max points remain the same as dp[i-1]
            // 2. Take i: add points[i] to dp[i-2] (since we cannot take i-1)
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + points[i]);
        }

        // Step 5: Return the maximum points we can earn considering all numbers
        return dp[maxVal];
    }
}

/*
====================== Key Points for Revision ======================

1. points[i] = total points earned by taking all occurrences of number i.

2. dp[i] = maximum points earned considering numbers 0 to i.

3. Recurrence relation:
   dp[i] = max(dp[i-1], dp[i-2] + points[i])
   - Skip i → dp[i-1]
   - Take i → dp[i-2] + points[i] (cannot take i-1)

4. Base cases:
   - dp[0] = points[0]
   - dp[1] = max(points[0], points[1])

5. Final answer = dp[maxVal]

6. Analogy: This is similar to the "House Robber" problem where adjacent houses (numbers) cannot both be taken.

7. Time Complexity: O(N + maxVal)
   - N = length of nums
   - maxVal = maximum number in nums

8. Space Complexity: O(maxVal) for points and dp arrays.

======================================================================
*/
