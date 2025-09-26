class Solution04 {
    public int rob(int[] nums) {

        // Base cases
        if (nums == null || nums.length == 0) return 0; // No houses → no money
        if (nums.length == 1) return nums[0];          // Only one house → rob it

        // dp[i] = maximum money that can be robbed from first i+1 houses
        int[] dp = new int[nums.length];

        // Initialize base cases for DP
        dp[0] = nums[0]; // Only first house → rob it
        dp[1] = Math.max(nums[0], nums[1]); // Choose max of first two houses

        // Recurrence relation:
        // dp[i] = max(dp[i-1], nums[i] + dp[i-2])
        // Explanation:
        // dp[i-1] → maximum money if we skip current house i
        // nums[i] + dp[i-2] → maximum money if we rob current house i 
        //                        (cannot rob previous house i-1, so add dp[i-2])
        
        for (int i = 2; i <= dp.length - 1; i++) {
            dp[i] = Math.max(dp[i-1], nums[i] + dp[i-2]); // Choose the better option
        }

        // dp[nums.length - 1] contains the maximum money we can rob
        return dp[nums.length - 1];
    }
}


/* 
 // Dynamic Programming → Bottom-Up → Space Optimized
 
class Solution04 {
    public int rob(int[] nums) {

        // Base cases
        if (nums == null || nums.length == 0) return 0; // No houses → no money
        if (nums.length == 1) return nums[0];          // Only one house → rob it

        // prev2 → dp[i-2], prev1 → dp[i-1]
        int prev2 = nums[0];                     // Maximum money till house 0
        int prev1 = Math.max(nums[0], nums[1]);  // Maximum money till house 1

        // Compute dp[i] iteratively for i >= 2
        for (int i = 2; i < nums.length; i++) {
            int current = Math.max(prev1, nums[i] + prev2); // Recurrence relation
            prev2 = prev1;  // Shift prev2 to previous house
            prev1 = current; // Shift prev1 to current house
        }

        // prev1 now contains the maximum money we can rob
        return prev1;
    }
}
 */

