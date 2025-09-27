/*
1137. N-th Tribonacci Number

The Tribonacci sequence Tn is defined as follows: 
T0 = 0, T1 = 1, T2 = 1, and for n >= 0:
Tn+3 = Tn + Tn+1 + Tn+2

Given an integer n, return the value of Tn.

Example 1:
Input: n = 4
Output: 4
Explanation:
T3 = 0 + 1 + 1 = 2
T4 = 1 + 1 + 2 = 4

Example 2:
Input: n = 25
Output: 1389537

Constraints:
0 <= n <= 37
The answer is guaranteed to fit within a 32-bit integer, i.e., answer <= 2^31 - 1.
*/


class Solution01 {
    public int tribonacci(int n) {
        // Base cases
        if (n == 0) return 0; // T0
        if (n == 1) return 1; // T1
        if (n == 2) return 1; // T2

        // Initialize the first three numbers of the Tribonacci sequence
        int T0 = 0;
        int T1 = 1;
        int T2 = 1;

        // Variable to store current Tribonacci number
        int current = 0;

        // Compute from T3 up to Tn
        for (int i = 3; i <= n; i++) {
            current = T0 + T1 + T2; // Tn = Tn-1 + Tn-2 + Tn-3

            // Shift values for the next iteration
            T0 = T1;
            T1 = T2;
            T2 = current;
        }

        // T2 always holds the latest Tribonacci number after the loop
        return T2;
    }
}
