class FibonacciOptimized {

    /**
     * Concept:
     * This is the Space-Optimized Bottom-Up DP approach for Fibonacci.
     * Instead of keeping an entire dp array, we only keep track of the
     * last two Fibonacci numbers at each step (since fib(n) depends
     * only on fib(n-1) and fib(n-2)).
     *
     * Time Complexity (TC):
     * O(n) — we compute each Fibonacci value from 2 to n exactly once.
     *
     * Space Complexity (SC):
     * O(1) — we only use a constant amount of extra space (two variables),
     * instead of an array of size n.
     */
    public static int fib(int n) {
        // Base cases
        if (n <= 1) {
            return n;
        }

        // prev2 stores fib(i-2), prev1 stores fib(i-1)
        int prev2 = 0;
        int prev1 = 1;

        // current will hold fib(i)
        int current = 0;

        // Compute iteratively from 2 to n
        for (int i = 2; i <= n; i++) {
            current = prev1 + prev2; // fib(i) = fib(i-1) + fib(i-2)

            // Shift values for next iteration
            prev2 = prev1;
            prev1 = current;
        }

        return current; // fib(n)
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println("Fibonacci of " + n + " is: " + fib(n));
    }
}
