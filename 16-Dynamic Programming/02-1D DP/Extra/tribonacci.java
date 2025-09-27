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
        
        if(n == 0 ) return 0;
        if(n == 1 ) return 1;
        if(n == 2 ) return 1;

        int T0 = 0;
        int T1 = 1;
        int T2 = 1;

        int current = 0;
        for (int i = 3; i <= n; i++) {
            current = T0 + T1 + T2; // sum of previous three terms
            T0 = T1; // shift
            T1 = T2;
            T2 = current;
        }
        return current;
    }
}