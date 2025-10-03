/**
 * 376. Wiggle Subsequence
 * Medium
 * 
 * Given an integer array nums, a wiggle sequence is a sequence where the differences 
 * between successive numbers strictly alternate between positive and negative. 
 * The first difference (if one exists) may be either positive or negative. 
 * A sequence with fewer than two elements is trivially a wiggle sequence.
 * 
 * Return the length of the longest subsequence that is a wiggle sequence of nums.
 * 
 * Example 1:
 * Input: nums = [1,7,4,9,2,5]
 * Output: 6
 * Explanation: The entire sequence is a wiggle sequence.
 * 
 * Example 2:
 * Input: nums = [1,17,5,10,13,15,10,5,16,8]
 * Output: 7
 * 
 * Example 3:
 * Input: nums = [1,2,3,4,5,6,7,8,9]
 * Output: 2
 * 
 * Constraints:
 * 1 <= nums.length <= 1000
 * 0 <= nums[i] <= 1000
 */


class Solution12 {
    public int wiggleMaxLength(int[] nums) {
        // Edge case: empty array
        if (nums.length == 0) return 0;

        // Arrays to store the length of the longest wiggle subsequence ending at index i
        // up[i] → last difference was positive
        // down[i] → last difference was negative
        int[] up = new int[nums.length];
        int[] down = new int[nums.length];

        // Base case: a single element is trivially a wiggle subsequence
        up[0] = 1;
        down[0] = 1;

        /* 
        -----------------------------
        Conceptual Explanation:
        -----------------------------
        1️⃣ What up[i] and down[i] mean:
           - up[i]   -> length of longest wiggle subsequence ending at index i 
                        where the last difference is positive
           - down[i] -> length of longest wiggle subsequence ending at index i 
                        where the last difference is negative
           *Think of it like tracking two "paths" at each number: one going up, one going down.*
        
        2️⃣ Initialization:
           - A single number is always a wiggle sequence of length 1
           - So both up and down start at 1 for the first element

        3️⃣ Loop through the array:
           for (int i = 1; i < nums.length; i++)
           - Start from the second element
           - Compare nums[i] with nums[i-1] to decide positive, negative, or zero difference

        4️⃣ Case 1: Positive difference
           if (nums[i] - nums[i-1] > 0)
           - The difference went up
           - Extend a subsequence that previously ended with negative difference
             up[i] = down[i-1] + 1
           - The "down" sequence stays the same
             down[i] = down[i-1]

        5️⃣ Case 2: Negative difference
           else if (nums[i] - nums[i-1] < 0)
           - The difference went down
           - Extend a subsequence that previously ended with positive difference
             down[i] = up[i-1] + 1
           - The "up" sequence stays the same
             up[i] = up[i-1]

        6️⃣ Case 3: Zero difference
           else
           - No wiggle possible with difference 0
           - Carry forward the previous lengths
             up[i] = up[i-1]
             down[i] = down[i-1]

        7️⃣ Final answer:
           return Math.max(up[nums.length-1], down[nums.length-1])
           - Maximum of the last element in up and down gives the length of the longest wiggle subsequence

        ✅ Analogy:
           - Imagine two runners: up runner and down runner
           - Each number is a checkpoint
           - If number goes up → up runner extends using down runner's path
           - If number goes down → down runner extends using up runner's path
           - If no change → runners keep previous lengths
           - At the end → longer runner gives the answer
        -----------------------------
        */


        // Loop through the array starting from the second element
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] - nums[i-1] > 0) {
                // Current difference positive → extend a subsequence that previously ended with negative difference
                up[i] = down[i-1] + 1;
                down[i] = down[i-1]; // negative-length remains the same
            } else if (nums[i] - nums[i-1] < 0) {
                // Current difference negative → extend a subsequence that previously ended with positive difference
                down[i] = up[i-1] + 1;
                up[i] = up[i-1]; // positive-length remains the same
            } else {
                // Current difference zero → no change, copy previous lengths
                up[i] = up[i-1];
                down[i] = down[i-1];
            }
        }

        // Maximum of the last element in up and down gives the length of the longest wiggle subsequence
        return Math.max(up[nums.length-1], down[nums.length-1]);
    }
}

/*
-----------------------------
Key Concepts:
-----------------------------
1️⃣ Wiggle subsequence:
   - Differences between consecutive numbers must strictly alternate in sign (+/-).

2️⃣ up[i] and down[i]:
   - up[i] → length of longest wiggle ending at index i with last difference positive
   - down[i] → length of longest wiggle ending at index i with last difference negative

3️⃣ Base case:
   - Single element is a wiggle sequence → length 1

4️⃣ Loop logic:
   - If current difference > 0 → extend subsequence ending with negative difference
   - If current difference < 0 → extend subsequence ending with positive difference
   - If current difference = 0 → no change

5️⃣ Result:
   - Maximum between up[n-1] and down[n-1] gives longest wiggle subsequence
-----------------------------
Example:
nums = [1,7,4,9,2,5]
- Differences: +6, -3, +5, -7, +3
- up array:    1,2,2,3,3,4
- down array:  1,1,3,3,5,5
- Answer: max(up[5], down[5]) = 6
*/
