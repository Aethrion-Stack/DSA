class Solution03 {
    public int frogJump(int[] heights, int k) {
        int n = heights.length;

        if (k <= 0) return -1;       // Invalid jump length
        if (n == 0 || n == 1) return 0; // No energy needed

        // dp[i] = minimum energy to reach step i
        int[] dp = new int[n];
        dp[0] = 0; // starting step

        // Fill dp array
        for (int i = 1; i < n; i++) {
            int minEnergy = Integer.MAX_VALUE;

            // Try jumping from all previous steps within range k
            for (int j = 1; j <= k; j++) {
                if (i - j >= 0) { // valid previous step
                    int jumpEnergy = Math.abs(heights[i] - heights[i - j]);
                    minEnergy = Math.min(minEnergy, dp[i - j] + jumpEnergy);
                }
            }

            dp[i] = minEnergy; // store minimum energy to reach step i
        }

        // Minimum energy to reach last step
        return dp[n - 1];
    }
}
