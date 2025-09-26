class Solution05 {
    public int rob(int[] nums) {
        int n = nums.length;

        // Base cases
        if (n == 0) return 0;       // No houses
        if (n == 1) return nums[0]; // Only one house → rob it

        // Case 1: Rob houses from index 0 to n-2 (exclude last house)
        int case1 = robLinear(nums, 0, n - 2);

        // Case 2: Rob houses from index 1 to n-1 (exclude first house)
        int case2 = robLinear(nums, 1, n - 1);

        // Maximum of the two cases
        return Math.max(case1, case2);
    }

    // Helper function for linear House Robber (space-optimized)
    // Reccurence Relation
    // dp[i] = max(dp[i-1], nums[i] + dp[i-2])

    public int robLinear(int[] nums, int start, int end) {
        int prev2 = 0; // dp[i-2]
        int prev1 = 0; // dp[i-1]

        // Compute DP values in a rolling fashion
        
        // Recurrence relation used:
        // dp[i] = max(dp[i-1], nums[i] + dp[i-2])
        // Meaning:
        // either skip current house (dp[i-1]) 
        // or rob current house + best up to i-2 (nums[i] + dp[i-2])
        for (int i = start; i <= end; i++) {
            int current = Math.max(prev1, nums[i] + prev2); // Recurrence relation
            prev2 = prev1;
            prev1 = current;
        }

        return prev1; // Maximum money we can rob in this range
    }
}
