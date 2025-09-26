import java.util.Arrays;

class FibonacciMemoization {

    // dp array to store already computed Fibonacci numbers
    static int[] dp;

    /**
     * Concept:
     * This is the Fibonacci calculation using Recursion + Memoization (Top-Down DP).
     * We break the problem into subproblems (fib(n-1), fib(n-2)) and store
     * their results in an array (dp) so that each subproblem is solved only once.
     *
     * Time Complexity (TC):
     * O(n) because each Fibonacci value from 0 to n is computed only once
     * and then reused from the dp array.
     *
     * Space Complexity (SC):
     * O(n) for the dp array + O(n) recursion call stack = O(n) overall.
     */

    public static int fib(int n) {
        // Base case
        if (n <= 1) {
            return n;
        }

        // If value already computed, return it
        if (dp[n] != -1) {
            return dp[n];
        }

        // Otherwise compute and store it in dp array
        dp[n] = fib(n - 1) + fib(n - 2);

        return dp[n];
    }

    public static void main(String[] args) {
        int n = 10;

        // Initialize dp array with -1 meaning "not computed yet"
        dp = new int[n + 1];
        Arrays.fill(dp, -1);

        // Print Fibonacci of n
        System.out.println("Fibonacci of " + n + " is: " + fib(n));
    }
}
