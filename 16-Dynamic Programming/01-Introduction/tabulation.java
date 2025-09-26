
// Top-Down Approach (Recursion + Memoization (Top-Down DP))
class FibonacciDP {

    /**
     * Concept:
     * This is the Bottom-Up Dynamic Programming (Tabulation) approach to compute Fibonacci numbers.
     * We start from the smallest subproblems (fib(0) and fib(1)) and build up
     * to the desired fib(n) by filling a dp array iteratively.
     *
     * Instead of recursion, we use a loop to compute each Fibonacci number once,
     * which avoids repeated computations and stack overflow issues.
     *
     * Time Complexity (TC):
     * O(n) because we compute each Fibonacci value from 2 to n exactly once in the loop.
     *
     * Space Complexity (SC):
     * O(n) for the dp array to store Fibonacci values.
     * (This can be reduced to O(1) if we only store the last two numbers.)
     */
    public static int fib(int n) {
        // Base cases
        if (n <= 1) {
            return n;
        }

        // dp array where dp[i] stores fib(i)
        int[] dp = new int[n + 1];

        // Initial values
        dp[0] = 0;
        dp[1] = 1;

        // Build the dp array iteratively
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2]; // current fib = sum of previous two fib numbers
        }

        return dp[n]; // answer is at index n
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println("Fibonacci of " + n + " is: " + fib(n));
    }
}
