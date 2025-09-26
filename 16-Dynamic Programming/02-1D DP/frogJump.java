class Solution02 {
    public int frogJump(int[] heights) {
        int n = heights.length;
        
        if (n == 0) return 0;        // No steps, no energy
        if (n == 1) return 0;        // Already at the first step, energy = 0

        // prev2 = min energy to reach step 0
        int prev2 = 0;
        // prev1 = min energy to reach step 1
        int prev1 = Math.abs(heights[1] - heights[0]);

        int currentEnergy = 0;

        // Iterate from step 2 to step n-1
        for (int i = 2; i < n; i++) {
            // Minimum energy to reach current step:
            // Either jump from previous step or jump from step before previous
            currentEnergy = Math.min(
                prev1 + Math.abs(heights[i] - heights[i - 1]),  // jump 1 step
                prev2 + Math.abs(heights[i] - heights[i - 2])   // jump 2 steps
            );

            // Shift for next iteration
            prev2 = prev1;
            prev1 = currentEnergy;
        }

        // Minimum energy to reach last step
        return prev1;
    }
}
