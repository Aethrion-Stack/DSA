class Solution3 {
    public int countGoodNumbers(long n) {
        int MOD = 1_000_000_007;
        long evenChoices = 5; 
        long primeChoices = 4; 

        long result = 1;
        for (int i = 0; i < n; i++) {
            if (i%2 == 0) {
                result = result * evenChoices % MOD;
            }else{
                result = result * primeChoices % MOD;
            }
        }
        return (int) result;
    }
    public static void main(String[] args) {
        Solution3 sol = new Solution3();
        System.out.println("Good strings of length 1: " + sol.countGoodNumbers(1)); // 5
        System.out.println("Good strings of length 2: " + sol.countGoodNumbers(2)); // 20
        System.out.println("Good strings of length 3: " + sol.countGoodNumbers(3)); // 100
        System.out.println("Good strings of length 4: " + sol.countGoodNumbers(4)); //400
        System.out.println("Good strings of length 4: " + sol.countGoodNumbers(5)); //400
    }
}
/*
Problem: Count Good Digit Strings

A digit string is a string made up of digits from 0 to 9.
Example: "2582", "014", "735"

A digit string is considered **good** if:
1. All digits at **even indices (0-based)** are **even numbers**.
   - Even digits: 0, 2, 4, 6, 8 → (5 choices)
2. All digits at **odd indices (0-based)** are **prime digits**.
   - Prime digits: 2, 3, 5, 7 → (4 choices)

Examples:
✔️ "2582" is good:
    - Index 0 = 2 → even ✅
    - Index 1 = 5 → prime ✅
    - Index 2 = 8 → even ✅
    - Index 3 = 2 → prime ✅

❌ "3245" is not good:
    - Index 0 = 3 → NOT even ❌

Your Task:
Given an integer n (length of the digit string),
Return the total number of possible **good digit strings** of length n.

➡️ Since the result can be very large, return it **modulo 10^9 + 7 (i.e., 1_000_000_007)**

Constraints:
- n can be very large (even up to 10^15), so your solution must be efficient.
- Leading zeros are allowed (e.g., "0482" is valid).

Goal:
Return (5 ^ numberOfEvenPositions) * (4 ^ numberOfOddPositions) % 1_000_000_007
- Even positions: index 0, 2, 4, ... → count = (n + 1) / 2
- Odd positions: index 1, 3, 5, ... → count = n / 2

Each position in the string has a fixed number of digit choices based on its index:
 - Even indices (0, 2, 4, ...) → 5 choices (even digits: 0, 2, 4, 6, 8)
 - Odd indices (1, 3, 5, ...) → 4 choices (prime digits: 2, 3, 5, 7)

 Total combinations are calculated using the Rule of Product:
 - If a position has `m` choices, and there are `k` such positions, then total = m * m * ... * m = m^k
 - Since each digit position is independent, we multiply choices across all positions

You multiply the number of choices per position because of the Rule of Product in combinatorics.

We take result * choices at each position and use modulo to avoid overflow and follow constraints

*/

/* // Optimal Solution
class Solution {
    public int countGoodNumbers(long n) {
        int MOD = 1_000_000_007;

        long evenCount = (n + 1) / 2;  // positions at index 0, 2, 4, ...
        long oddCount = n / 2;         // positions at index 1, 3, 5, ...

        long evenWays = modPow(5, evenCount, MOD);
        long oddWays = modPow(4, oddCount, MOD);

        return (int)((evenWays * oddWays) % MOD);
    }

    // Fast Modular Exponentiation (O(log n))
    private long modPow(long base, long exp, int mod) {
        long result = 1;
        base %= mod;

        while (exp > 0) {
            if (exp % 2 == 1) result = (result * base) % mod;
            base = (base * base) % mod;
            exp /= 2;
        }
        return result;
    }
}
 */
