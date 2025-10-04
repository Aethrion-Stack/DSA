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
        
    }
}