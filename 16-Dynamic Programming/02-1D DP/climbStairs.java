class Solution01 {
    public int climbStairs(int n) {

        // Base cases:
        // 0 steps → 1 way (do nothing)
        // 1 step  → 1 way (take 1 step)
        if (n == 0) return 1;
        if (n == 1) return 1;

        // prev2 stores ways to reach (i-2)th step
        int prev2 = 1; // ways(0)
        // prev1 stores ways to reach (i-1)th step
        int prev1 = 1; // ways(1)

        // current will store ways to reach the ith step
        int current = 0;

        // Iteratively compute ways to reach each step from 2 to n
        for (int i = 2; i <= n; i++) {
            // Number of ways to reach ith step = sum of ways to reach
            // (i-1)th step and (i-2)th step
            current = prev1 + prev2;

            // Shift prev1 and prev2 for next iteration
            prev2 = prev1;
            prev1 = current; 
        }

        // current now contains ways to reach nth step
        return current;
    }
}
